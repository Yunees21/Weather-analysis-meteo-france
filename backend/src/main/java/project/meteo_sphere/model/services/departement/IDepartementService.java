package project.meteo_sphere.model.services.departement;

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
    Departement findByIdDepartment(Integer id);
}
