package project.meteo_sphere.model.services.station;

import project.meteo_sphere.model.entities.Station;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface IStationService {

    /**
     * Finds a station by its identifier.
     * @param id the station identifier
     * @return a CompletableFuture containing the Station
     */
    CompletableFuture<Station> findByStationId(Integer id);

    /**
     * Retrieves all stations.
     * @return a CompletableFuture containing a list of all Stations
     */
    CompletableFuture<List<Station>> findAllStations();
}
