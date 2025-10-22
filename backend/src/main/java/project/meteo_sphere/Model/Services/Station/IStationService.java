package project.meteo_sphere.Model.Services.Station;

import project.meteo_sphere.Model.Entities.Station;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface IStationService {

    CompletableFuture<Station> findByStationId(Integer id);

    CompletableFuture<List<Station>> findAllStations();
}
