package project.meteo_sphere.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.meteo_sphere.Model.Entities.Observation;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité Observation .
 */
@Repository
public interface ObservationRepository extends JpaRepository<Observation, Integer> {

    /**
     * trouver une observation par son Id
     */
    Optional<Observation> findById(Integer id);

    /**
     * trouver toutes les observation par station
     */
    List<Observation> findByStation_IdStation(Integer id_station);

    /**
     * Trouver toutes les observations par periode.
     */
    List<Observation> findByPeriode_IdPeriode(Integer id_periode);

}
