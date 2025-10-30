package project.meteo_sphere.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import project.meteo_sphere.Model.Entities.Station;
import project.meteo_sphere.Model.Services.Station.IStationService;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/stations")
public class StationController {

    @Autowired
    private IStationService service;


    /**
     * Gets a station by its ID.
     * @param id the ID of the station
     * @return ResponseEntity containing the station if found, or 404 if not found
     */
    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Station>> findByStationId(@PathVariable Integer id) {
        CompletableFuture<Station> stationFuture = this.service.findByStationId(id);

        return stationFuture.thenApply(station -> {
            if (station != null) {
                return ResponseEntity.ok(station);
            } else {
                return ResponseEntity.notFound().build();
            }
        });
    }

    /**
     * Gets all stations.
     * @return ResponseEntity containing the list of all stations
     */
    @GetMapping
    public CompletableFuture<ResponseEntity<Iterable<Station>>> findAll() {
        CompletableFuture<List<Station>> stationsFuture = this.service.findAllStations();

        return stationsFuture.thenApply(stations -> ResponseEntity.ok(stations));
    }


}
