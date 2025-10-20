package project.meteo_sphere.Controllers;

import java.util.concurrent.CompletableFuture;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import project.meteo_sphere.Model.Services.Departement.IDepartementService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import project.meteo_sphere.Model.Entities.Departement;

/**
 * REST controller for managing Departement entities.
 * All routes are prefixed with /departement.
 */
@RestController
@RequestMapping("/departement")
public class DepartementController {

    private final IDepartementService departementService;

    /**
     * Constructor of the DepartmentController class
     * 
     * @param departementService The service handling Departement related operations
     */
    public DepartementController(IDepartementService departementService) {
        this.departementService = departementService;
    }

    /**
     * Gets a region by its id
     * 
     * @param id The id of the region
     * 
     * @return A response containing a departement if found, or a 404 response if not
     */
    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Departement>> findByIdDepartement(@PathVariable Integer id) {

        CompletableFuture<Departement> dep = this.departementService.findByIdDepartment(id);

        CompletableFuture<ResponseEntity<Departement>> responseFuture = dep.thenApply(departement -> {
            ResponseEntity<Departement> response;
            if (departement != null) {
                response = ResponseEntity.ok(departement);
            } else {
                response = ResponseEntity.notFound().build();
            }
            return response;
        });

        return responseFuture;
    }
}
