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
            return ResponseEntity.status(500).body("Internal server error: " + e.getMessage());
        }
    }

    @GetMapping("/station/{idStation}")
    public ResponseEntity<?> getObservationsByStation(@PathVariable Integer idStation) {
        try {
            List<Observation> observations = observationService.getByStation(idStation);
            if (observations != null && !observations.isEmpty()) {
                return ResponseEntity.ok(observations);
            } else {
                return ResponseEntity.status(404).body("Aucune observation trouvée pour cette station");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur interne du serveur : " + e.getMessage());
        }
    }

    @GetMapping("/periode/{idPeriode}")
    public ResponseEntity<?> getObservationsByPeriode(@PathVariable Integer idPeriode) {
        try {
            List<Observation> observations = observationService.getByPeriode(idPeriode);
            if (observations != null && !observations.isEmpty()) {
                return ResponseEntity.ok(observations);
            } else {
                return ResponseEntity.status(404).body("Aucune observation trouvée pour cette période");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur interne du serveur : " + e.getMessage());
        }
    }

}
