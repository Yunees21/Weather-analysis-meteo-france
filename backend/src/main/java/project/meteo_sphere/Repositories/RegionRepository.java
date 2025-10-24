package project.meteo_sphere.Repositories;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import project.meteo_sphere.Model.Entities.Region;

/**
 * Repository interface for Region entity.
 */
public interface RegionRepository extends JpaRepository<Region, Integer> {


    /**
     * Finds a region by name.
     * @param nom the region name
     * @return Region
     */
     Optional<Region> findByNom(String nom);
}


