package project.meteo_sphere.RegionTests;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import project.meteo_sphere.Model.Entities.Region;
import project.meteo_sphere.Model.Services.Region.RegionService;
import project.meteo_sphere.Repositories.RegionRepository;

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
}
