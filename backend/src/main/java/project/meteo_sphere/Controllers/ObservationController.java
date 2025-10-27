package project.meteo_sphere.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project.meteo_sphere.Model.Entities.Observation;
import project.meteo_sphere.Model.Services.ObservationService;
import project.meteo_sphere.dto.StatResult;
import org.springframework.http.*;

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

    @GetMapping("/station/{idStation}/periode/{idPeriode}")
    public ResponseEntity<?> getObservationsByStationAndPeriode(
            @PathVariable Integer idStation,
            @PathVariable Integer idPeriode) {
        try {
            Optional<Observation> observation = observationService.getByStationAndPeriode(idStation, idPeriode);
            if (observation.isPresent()) {
                return ResponseEntity.ok(observation.get());
            } else {
                return ResponseEntity.status(404)
                        .body("Aucune observation trouvée pour cette période et cette station");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur interne du serveur : " + e.getMessage());
        }
    }

    @GetMapping("/departement/{idDepartement}")
    public ResponseEntity<?> getObservationsByDepartement(@PathVariable Integer idDepartement) {
        try {
            List<Observation> observations = observationService.getByDepartement(idDepartement);
            if (observations != null && !observations.isEmpty()) {
                return ResponseEntity.ok(observations);
            } else {
                return ResponseEntity.status(404).body("Aucune observation trouvée pour ce departement");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur interne du serveur : " + e.getMessage());
        }
    }

    @GetMapping("/station/{idStation}/moyennetemperature/moyenne")
    public ResponseEntity<?> getAverageTemperatureByStation(@PathVariable Integer idStation) {
        try {
            Double moyenne = observationService.getAverageTemperatureByStation(idStation);
            if (moyenne != null) {
                return ResponseEntity.ok(moyenne);
            } else {
                return ResponseEntity.status(404).body("Aucune donnée trouvée pour cette station");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur interne du serveur : " + e.getMessage());
        }
    }

    @GetMapping("/station/{idStation}/moyennetemperature/minimal")
    public ResponseEntity<?> getMinTemperatureByStation(@PathVariable Integer idStation) {
        try {
            Double moyenne = observationService.getMinTemperatureByStation(idStation);
            if (moyenne != null) {
                return ResponseEntity.ok(moyenne);
            } else {
                return ResponseEntity.status(404).body("Aucune donnée trouvée pour cette station");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur interne du serveur : " + e.getMessage());
        }
    }

    @GetMapping("/station/{idStation}/moyennetemperature/maximal")
    public ResponseEntity<?> getMaxTemperatureByStation(@PathVariable Integer idStation) {
        try {
            Double moyenne = observationService.getMaxTemperatureByStation(idStation);
            if (moyenne != null) {
                return ResponseEntity.ok(moyenne);
            } else {
                return ResponseEntity.status(404).body("Aucune donnée trouvée pour cette station");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur interne du serveur : " + e.getMessage());
        }
    }

    @GetMapping("/station/{idStation}/latest")
    public ResponseEntity<?> getLatestObservationByStation(@PathVariable Integer idStation) {
        try {
            Optional<Observation> latest = observationService.getLatestByStation(idStation);
            if (latest.isPresent()) {
                return ResponseEntity.ok(latest.get());
            } else {
                return ResponseEntity.status(404).body("Aucune observation trouvée pour cette station");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur interne du serveur : " + e.getMessage());
        }
    }























}
