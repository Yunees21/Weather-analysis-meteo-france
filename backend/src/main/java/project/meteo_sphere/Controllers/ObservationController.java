package project.meteo_sphere.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project.meteo_sphere.Model.Entities.Observation;
import project.meteo_sphere.Model.Services.ObservationService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/observations")
public class ObservationController {

    @Autowired
    private ObservationService observationService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getObservationById(@PathVariable Integer id) {
        try {
            Optional<Observation> obs = observationService.getObservationById(id);
            if (obs.isPresent()) {
                return ResponseEntity.ok(obs.get());
            } else {
                return ResponseEntity.status(404).body("Observation not found");
            }
        } catch (Exception e) {
            e.printStackTrace(); // <== ça affichera la vraie cause dans les logs
            return ResponseEntity.status(500).body("Internal server error: " + e.getMessage());
        }
    }

    @GetMapping("/station/{idStation}")
    public List<Observation> getObservationsByStation(@PathVariable Integer idStation) {
        return observationService.getByStation(idStation);
    }

    @GetMapping("/periode/{idPeriode}")
    public List<Observation> getObservationsByPeriode(@PathVariable Integer idPeriode) {
        return observationService.getByPeriode(idPeriode);
    }
}
