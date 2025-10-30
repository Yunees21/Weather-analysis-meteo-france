package project.meteo_sphere.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.EntityGraph;

import io.lettuce.core.dynamic.annotation.Param;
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
    
    /**
     * Trouver une observation par station et par periode.
     */
    Optional<Observation> findByPeriode_IdPeriodeAndStation_IdStation(Integer idPeriode, Integer idStation);


    

    
    @EntityGraph(attributePaths = {
        "station",
        "station.departement",
        "station.departement.region",
        "periode"
    })
    List<Observation> findAllByPeriode_IdPeriode(Integer idPeriode);

    
    List<Observation> findAllByStation_IdStationAndPeriode_IdPeriode(Integer idStation, Integer idPeriode);



    /**
     * Trouver toutes les observations d'un departement.
     */
    @Query("SELECT o FROM Observation o WHERE o.station.departement.idDepartement = :idDepartement")
    List<Observation> findByDepartement_IdDepartement(@Param("idDepartement") Integer idDepartement);


    /**
     * Obtenir la moyenne des temperatures moyennes pour une station
     */
    @Query("SELECT AVG(o.TM) FROM Observation o WHERE o.station.idStation = :idStation")
    Double findAverageTemperatureByStation(@Param("idStation") Integer idStation);

    /**
     * Obtenir la moyenne des temperatures maximales pour une station
     */
    @Query("SELECT AVG(o.TX) FROM Observation o WHERE o.station.idStation = :idStation")
    Double findMaxTemperatureByStation(@Param("idStation") Integer idStation);


    /**
     * Obtenir la moyenne des temperatures minimales pour une station
     */
    @Query("SELECT AVG(o.TN) FROM Observation o WHERE o.station.idStation = :idStation")
    Double findMinTemperatureByStation(@Param("idStation") Integer idStation);

     /**
     * Obtenir la dernière observation d'une station.
     * 
     */
    @Query("SELECT o FROM Observation o WHERE o.station.idStation = :idStation " +
            "ORDER BY o.periode.date_fin DESC LIMIT 1")
    Optional<Observation> findLatestByStation(@Param("idStation") Integer idStation);

}
