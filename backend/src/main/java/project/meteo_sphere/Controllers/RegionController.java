package project.meteo_sphere.Controllers;

import java.util.concurrent.CompletableFuture;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import project.meteo_sphere.Model.Entities.Departement;
import project.meteo_sphere.Model.Entities.Region;
import project.meteo_sphere.Model.Services.Region.IRegionService;
import project.meteo_sphere.Repositories.Region.RegionWithDepartmentsDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


/**
 * REST controller for managing Region entities.
 * All routes are prefixed with /region.
 */
@RestController
@RequestMapping("/region")
public class RegionController {
    private final IRegionService regionService;

    /*
     * Constructor for RegionController.
     * 
     * @param regionService the service handling region operations
     */
    public RegionController(IRegionService regionService) {
        this.regionService = regionService;
    }

    /**
     * Gets a region by its id.
     *
     * @param id the id of the region
     * @return ResponseEntity containing the region if found, or 404 if not found
     */
    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Region>> findByIdRegion(@PathVariable Integer id) {

        CompletableFuture<Region> reg = this.regionService.findByIdRegion(id);

        CompletableFuture<ResponseEntity<Region>> responseFuture = reg.thenApply(region -> {
            ResponseEntity<Region> response;
            if (region != null) {
                response = ResponseEntity.ok(region);
            } else {
                response = ResponseEntity.notFound().build();
            }
            return response;
        });

        return responseFuture;
    }

    @GetMapping
    public CompletableFuture<ResponseEntity<List<Region>>> getAllRegions() {

        CompletableFuture<List<Region>> regions = this.regionService.getAllRegion();

        CompletableFuture<ResponseEntity<List<Region>>> responseFuture = regions.thenApply(regionList -> {
            ResponseEntity<List<Region>> response;
            if (regionList != null && !regionList.isEmpty()) {
                response = ResponseEntity.ok(regionList);
            } else {
                response = ResponseEntity.notFound().build();
            }
            return response;
        });

        return responseFuture;
    }

    /**
     * Gets a region by its name.
     *
     * @param name the name of the region
     * @return ResponseEntity containing the region if found, or 404 if not found
     */
    @GetMapping("/name/{name}")
    public CompletableFuture<ResponseEntity<Region>> findRegionByName(@PathVariable String name) {

        CompletableFuture<Region> reg = this.regionService.findRegionByName(name);

        CompletableFuture<ResponseEntity<Region>> responseFuture = reg.thenApply(region -> {
            ResponseEntity<Region> response;
            if (region != null) {
                response = ResponseEntity.ok(region);
            } else {
                response = ResponseEntity.notFound().build();
            }
            return response;
        });

        return responseFuture;
    }

    /**
     * Creates a new region.
     * 
     * @param region the region to create
     * @return ResponseEntity containing the created region
     * 
     * @throws IllegalArgumentException if the region name is null or empty
     */
    @PostMapping
    public CompletableFuture<ResponseEntity<?>> createRegion(@RequestBody Region region) {
        try{
            CompletableFuture<Region> createdRegionFuture = this.regionService.createRegion(region);

            CompletableFuture<ResponseEntity<?>> responseFuture = createdRegionFuture.thenApply(createdRegion -> {
                return ResponseEntity.ok(createdRegion);
            });

            return responseFuture;
        } catch (IllegalArgumentException e) {
            return CompletableFuture.completedFuture(ResponseEntity.badRequest().body(e.getMessage()));
        }
    }
    

    /**
     * Gets the departements of a region by its id.
     * @param id the id of the region
     * @return ResponseEntity containing the RegionWithDepartmentsDTO if found, or 404 if not found
     */
    @GetMapping("/departements/{id}")
    public CompletableFuture<ResponseEntity<RegionWithDepartmentsDTO>> getDepartementsByRegion(@PathVariable Integer id) {
       
        CompletableFuture<RegionWithDepartmentsDTO> reg = this.regionService.getDepartementsByRegionId(id);

        CompletableFuture<ResponseEntity<RegionWithDepartmentsDTO>> responseFuture = reg.thenApply(regionDTO -> {
            ResponseEntity<RegionWithDepartmentsDTO> response;
            if (regionDTO != null) {
                response = ResponseEntity.ok(regionDTO);
            } else {
                response = ResponseEntity.notFound().build();
            }
            return response;
        });

        return responseFuture;
    }


    /**
     * Deletes a region by its id.
     * 
     * @param id the id of the region to delete
     * @return ResponseEntity indicating the result of the deletion
     */
    @DeleteMapping("/{id}")
    public CompletableFuture<ResponseEntity<?>> deleteRegion(@PathVariable Integer id) {
        try {
            CompletableFuture<Boolean> deleteFuture = this.regionService.deleteRegion(id);

            CompletableFuture<ResponseEntity<?>> responseFuture = deleteFuture.thenApply(deleted -> {
                return ResponseEntity.ok().build();
            });
            return responseFuture;
        } catch (IllegalArgumentException e) {
            return CompletableFuture.completedFuture(ResponseEntity.badRequest().body(e.getMessage()));
        }
    }

}
