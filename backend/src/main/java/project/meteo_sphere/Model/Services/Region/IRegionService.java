package project.meteo_sphere.Model.Services.Region;


import java.util.concurrent.CompletableFuture;

import project.meteo_sphere.Model.Entities.Region;

/*
 * Service interface for Region entity.
 */
public interface IRegionService {
     /**
     * Finds a region by Id.
     *
     * @param id the region identifier
     * @return a CompletableFuture containing the Region
     */
    CompletableFuture<Region> findByIdRegion(Integer id);

     /**
     * Finds a region by name.
     *
     * @param name the region name
     * @return a CompletableFuture containing the Region
     */
    CompletableFuture<Region> findRegionByName(String name);
}
