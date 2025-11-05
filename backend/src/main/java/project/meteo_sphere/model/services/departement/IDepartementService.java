package project.meteo_sphere.model.services.departement;

import java.util.concurrent.CompletableFuture;

import project.meteo_sphere.model.entities.Departement;

/**
 * Service interface for Department entity
 */
public interface IDepartementService {

    /**
     * Finds a Department by ID
     * 
     * @param id The Department identifier
     * 
     * @returns A CompletableFuture containing the Department
     */
    CompletableFuture<Departement> findByIdDepartment(Integer id);
}
