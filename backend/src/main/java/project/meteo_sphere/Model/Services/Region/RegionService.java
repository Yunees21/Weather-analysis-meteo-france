package project.meteo_sphere.Model.Services.Region;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import project.meteo_sphere.Model.Entities.Departement;
import project.meteo_sphere.Model.Entities.Region;
import project.meteo_sphere.Repositories.Region.RegionRepository;
import project.meteo_sphere.Repositories.Region.RegionWithDepartmentsDTO;

/*
 * Service for Region entity.
 */
@Service
public class RegionService implements IRegionService {

    private final RegionRepository regionRepository;

    /*
     * Constructor for RegionService.
     * 
     * @param regionRepository the repository handling region operations in the
     * database
     */
    public RegionService(RegionRepository regionRepository) {
        this.regionRepository = regionRepository;
    }

    @Async
    public CompletableFuture<Region> findByIdRegion(Integer id) {
        Region region = regionRepository.findById(id).orElse(null);
        return CompletableFuture.completedFuture(region);
    }

    @Override
    public CompletableFuture<Region> findRegionByName(String name) {
        Region region = regionRepository.findByNom(name).orElse(null);
        return CompletableFuture.completedFuture(region);
    }

    @Override
    public CompletableFuture<RegionWithDepartmentsDTO> getDepartementsByRegionId(Integer id) {
        return CompletableFuture.supplyAsync(() -> 
            regionRepository.findByIdWithDepartements(id)
                .map(region -> new RegionWithDepartmentsDTO(region.getIdRegion(),region.getNom(),region.getDepartements()))
                .orElse(null));
    }

    @Override
    public CompletableFuture<List<Region>> getAllRegion() {
        return CompletableFuture.supplyAsync(() -> regionRepository.findAll());
    }

    @Override
    public CompletableFuture<Region> createRegion(Region region) {

        if(region.getNom() == null || region.getNom().isEmpty()) {
            throw new IllegalArgumentException("Region name cannot be null or empty");
        }

        Region savedRegion = regionRepository.save(region);
        return CompletableFuture.completedFuture(savedRegion);
    }

    @Override
    public CompletableFuture<Boolean> deleteRegion(Integer id) {
        if(regionRepository.existsById(id)) {
            regionRepository.deleteById(id);
            return CompletableFuture.completedFuture(true);
        } else {
           throw new IllegalArgumentException("Region with id " + id + " does not exist");
        }
    }
}
