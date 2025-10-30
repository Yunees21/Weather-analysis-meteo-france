package project.meteo_sphere.RegionTests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import project.meteo_sphere.Model.Entities.Departement;
import project.meteo_sphere.Model.Entities.Region;
import project.meteo_sphere.Model.Services.Region.RegionService;
import project.meteo_sphere.Repositories.Region.RegionRepository;
import project.meteo_sphere.Repositories.Region.RegionWithDepartmentsDTO;

@ExtendWith(MockitoExtension.class)
public class RegionServiceTest {

    @Mock
    private RegionRepository regionRepository;

    @InjectMocks
    private RegionService regionService;

    @Test
    void testFindByIdRegion() throws Exception {
        Region region = new Region();
        region.setIdRegion(1);
        region.setNom("Occitanie");

        Mockito.when(regionRepository.findById(1)).thenReturn(Optional.of(region));

        CompletableFuture<Region> result = regionService.findByIdRegion(1);
        Assertions.assertEquals("Occitanie", result.get().getNom());
    }

    @Test
    void testFindRegionByName() throws Exception {
        Region region = new Region();
        region.setIdRegion(1);
        region.setNom("Occitanie");

        Mockito.when(regionRepository.findByNom("Occitanie")).thenReturn(Optional.of(region));

        CompletableFuture<Region> result = regionService.findRegionByName("Occitanie");
        Assertions.assertEquals("Occitanie", result.get().getNom());

        CompletableFuture<Region> notFound = regionService.findRegionByName("Inexistante");
        Assertions.assertTrue(notFound.get() == null);
    }

    @Test
    void testToStringRegion() {
        Region region = new Region();
        region.setIdRegion(1);
        region.setNom("Occitanie");

        Departement dep = new Departement();
        dep.setIdDepartement(1);
        dep.setNom("Gard");

        List<Departement> deps = new ArrayList<>();
        deps.add(dep);
        region.setDepartements(deps);

        String expected = "Region{id_region=1, nom='Occitanie', departementsCount=1}";
        assertEquals(expected, region.toString());
    }

    @Test
    void testFindByIdWithDepartements() throws Exception {
        Region region = new Region();
        region.setIdRegion(1);
        region.setNom("Occitanie");

        Departement dept1 = new Departement();
        dept1.setNom("Gard");
        dept1.setRegion(region);

        Departement dept2 = new Departement();
        dept2.setNom("Héraultfaux");
        dept2.setRegion(region);

        region.setDepartements(List.of(dept1, dept2));

        //found case
        Mockito.when(regionRepository.findByIdWithDepartements(1)).thenReturn(Optional.of(region));

        CompletableFuture<RegionWithDepartmentsDTO> resultFuture = regionService.getDepartementsByRegionId(1);
        RegionWithDepartmentsDTO result = resultFuture.get();

        Assertions.assertNotNull(result);
        Assertions.assertEquals("Occitanie", result.getNom());
        Assertions.assertEquals(2, result.getDepartements().size());
        Assertions.assertTrue(result.getDepartements().stream().anyMatch(d -> d.getNom().equals("Gard")));
        Assertions.assertFalse(result.getDepartements().stream().anyMatch(d -> d.getNom().equals("Hérault")));

        //not found case
        Mockito.when(regionRepository.findByIdWithDepartements(999)).thenReturn(Optional.empty());

        CompletableFuture<RegionWithDepartmentsDTO> notFoundFuture = regionService.getDepartementsByRegionId(999);
        RegionWithDepartmentsDTO notFound = notFoundFuture.get();
        Assertions.assertNull(notFound);
    }


    @Test
    void testGetAllRegion() throws Exception {
        Region region1 = new Region();
        region1.setIdRegion(1);
        region1.setNom("Occitanie");

        Region region2 = new Region();
        region2.setIdRegion(2);
        region2.setNom("Île-de-France");

        List<Region> regions = List.of(region1, region2);

        Mockito.when(regionRepository.findAll()).thenReturn(regions);

        CompletableFuture<List<Region>> resultFuture = regionService.getAllRegion();
        List<Region> result = resultFuture.get();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.stream().anyMatch(r -> r.getNom().equals("Occitanie")));
        Assertions.assertTrue(result.stream().anyMatch(r -> r.getNom().equals("Île-de-France")));
    }

    @Test
    void testCreateRegion() throws Exception {
        Region region = new Region();
        region.setNom("Bourgogne-Franche-Comté");

        Mockito.when(regionRepository.save(region)).thenAnswer(invocation -> {
            Region r = invocation.getArgument(0);
            r.setIdRegion(1);
            return r;
        });

        CompletableFuture<Region> resultFuture = regionService.createRegion(region);
        Region result = resultFuture.get();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.getIdRegion());
        Assertions.assertEquals("Bourgogne-Franche-Comté", result.getNom());

        //name is null
        Region invalidRegion = new Region();
        invalidRegion.setNom(null);

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            CompletableFuture<Region> invalidResultFuture = regionService.createRegion(invalidRegion);
            invalidResultFuture.get();
        });

        //name is empty
        Region emptyNameRegion = new Region();
        emptyNameRegion.setNom("");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            CompletableFuture<Region> emptyNameResultFuture = regionService.createRegion(emptyNameRegion);
            emptyNameResultFuture.get();
        });
    }

    @Test
    void testDeleteRegion() throws Exception {
        Mockito.when(regionRepository.existsById(1)).thenReturn(true);
        /*
         * ça retourne true quand on lui demande si un id de 1 existe ds la bd
         */
        
        Mockito.doNothing().when(regionRepository).deleteById(1);

        CompletableFuture<Boolean> resultFuture = regionService.deleteRegion(1);
        Boolean result = resultFuture.get();

        Assertions.assertTrue(result);

        Mockito.when(regionRepository.existsById(1)).thenReturn(false);

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            CompletableFuture<Boolean> invalidResultFuture = regionService.deleteRegion(1);
            invalidResultFuture.get();
        });
    }
}
