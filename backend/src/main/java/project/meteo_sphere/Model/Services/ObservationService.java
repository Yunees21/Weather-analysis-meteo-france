package project.meteo_sphere.Model.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project.meteo_sphere.Model.Entities.Observation;
import project.meteo_sphere.Repositories.ObservationRepository;

import java.math.BigDecimal;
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

    public Optional<Observation> getByStationAndPeriode(Integer id_station, Integer id_periode){
        return observationRepository.findByPeriode_IdPeriodeAndStation_IdStation(id_periode, id_station);
    } 

    public List<Observation> getByDepartement(Integer id_departement) {
        return observationRepository.findByDepartement_IdDepartement(id_departement);
    }

    public Double getAverageTemperatureByStation(Integer id_station){
        return observationRepository.findAverageTemperatureByStation(id_station);
    }
    
    public Double getMaxTemperatureByStation(Integer id_station){
        return observationRepository.findMaxTemperatureByStation(id_station);
    } 

    public Double getMinTemperatureByStation(Integer id_station){
        return observationRepository.findMinTemperatureByStation(id_station);
    }
    
    public Optional<Observation> getLatestByStation(Integer id_station){
        return observationRepository.findLatestByStation(id_station);
    } 
}
