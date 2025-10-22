package project.meteo_sphere.Model.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project.meteo_sphere.Model.Entities.Observation;
import project.meteo_sphere.Repositories.ObservationRepository;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for Observation entity.
 */
@Service
public class ObservationService {

    @Autowired
    private ObservationRepository observationRepository;

    public Optional<Observation> getObservationById(Integer id) {
        return observationRepository.findById(id);
    }

    public List<Observation> getByStation(Integer id_station) {
        return observationRepository.findByStation_IdStation(id_station);
    }

    public List<Observation> getByPeriode(Integer id_periode) {
        return observationRepository.findByPeriode_IdPeriode(id_periode);
    }

}
