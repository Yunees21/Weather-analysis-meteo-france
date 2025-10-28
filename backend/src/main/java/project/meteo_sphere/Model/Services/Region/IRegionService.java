package project.meteo_sphere.Model.Services.Region;


import java.util.List;
import java.util.concurrent.CompletableFuture;

import project.meteo_sphere.Model.Entities.Region;
import project.meteo_sphere.Repositories.Region.RegionWithDepartmentsDTO;
import project.meteo_sphere.Model.Entities.Departement;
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


    /**
     * Gets the list of regions.
     *
     * @return a CompletableFuture containing the list of regions
     */
    CompletableFuture<List<Region>> getAllRegion();

    /**
     * Gets the list of departements for a given region id.
     *
     * @param id the region id
     * @return a CompletableFuture containing the list of Departement
     */
    CompletableFuture<RegionWithDepartmentsDTO> getDepartementsByRegionId(Integer id);

    /**
     * Creates a new region.
     * @param region the region to create
     * @return a CompletableFuture containing the created Region
     * 
     * @throws IllegalArgumentException if the region name is null or empty
     */
    CompletableFuture<Region> createRegion(Region region);


    /**
     * Deletes a region by id.
     * 
     * @param id the id of the region to delete
     * @return a CompletableFuture containing true if the region was deleted, false otherwise
     * 
     * @throws IllegalArgumentException if the region with the given id does not exist
     */
    CompletableFuture<Boolean> deleteRegion(Integer id);
}
