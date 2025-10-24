package project.meteo_sphere.Model.Services.Region;

import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import project.meteo_sphere.Model.Entities.Region;
import project.meteo_sphere.Repositories.RegionRepository;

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

}
