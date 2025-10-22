package project.meteo_sphere.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import project.meteo_sphere.Model.Entities.Station;
import project.meteo_sphere.Model.Services.Station.IStationService;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/stations")
public class StationController {

    private final IStationService service;


    public StationController(IStationService service) {
        this.service = service;
    }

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


}
