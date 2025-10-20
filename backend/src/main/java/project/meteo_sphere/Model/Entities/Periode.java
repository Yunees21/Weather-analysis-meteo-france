package project.meteo_sphere.Model.Entities;

import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;

/**
 * Represents a time period for observations.
 */
@Entity
@Table(name = "PERIODE")
public class Periode {

    @Id
    @Column(name = "id_periode")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_periode;

    @Column(name = "date_debut")
    private LocalDate date_debut;

    @Column(name = "date_fin")
    private LocalDate date_fin;

    @OneToMany(mappedBy = "periode", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Observation> observations;

    /**
     * Default constructor.
     */
    public Periode() {
    }

    /**
     * Gets the unique id of the period.
     *
     * @return the period's id
     */
    public Integer getIdPeriode() {
        return id_periode;
    }

    /**
     * Sets the unique id of the period.
     *
     * @param id_periode the period's id
     */
    public void setIdPeriode(Integer id_periode) {
        this.id_periode = id_periode;
    }

    /**
     * Gets the start date of the period.
     *
     * @return the start date
     */
    public LocalDate getDateDebut() {
        return date_debut;
    }

    /**
     * Sets the start date of the period.
     *
     * @param date_debut the start date
     */
    public void setDateDebut(LocalDate date_debut) {
        this.date_debut = date_debut;
    }

    /**
     * Gets the end date of the period.
     *
     * @return the end date
     */
    public LocalDate getDateFin() {
        return date_fin;
    }

    /**
     * Sets the end date of the period.
     *
     * @param date_fin the end date
     */
    public void setDateFin(LocalDate date_fin) {
        this.date_fin = date_fin;
    }

    /**
     * Gets the list of observations associated with this period.
     *
     * @return list of observations
     */
    public List<Observation> getObservations() {
        return observations;
    }

    /**
     * Sets the list of observations associated with this period.
     *
     * @param observations list of observations
     */
    public void setObservations(List<Observation> observations) {
        this.observations = observations;
    }

}