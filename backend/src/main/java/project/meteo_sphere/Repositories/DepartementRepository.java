package project.meteo_sphere.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import project.meteo_sphere.Model.Entities.Departement;

/**
 * Repository interface for Departement entity
 */
public interface  DepartementRepository extends JpaRepository<Departement, Integer>{
    
}
