package project.meteo_sphere.Model.Entities;


import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Represents a department within a region.
 */
@Entity
@Table(name = "DEPARTEMENT")
public class Departement {

    @Id
    @Column(name = "id_departement")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_departement;

    @Column(name = "nom", unique = true)
    private String nom;

    @ManyToOne
    @JoinColumn(name = "id_region", nullable = false)
    private Region region;

    @OneToMany(mappedBy = "departement", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Station> stations;

    /**
     * Default constructor.
     */
    public Departement() {}

    /**
     * Gets the unique id of the department.
     *
     * @return department id
     */
    public Integer getIdDepartement() {
        return id_departement;
    }

    /**
     * Sets the unique id of the department.
     *
     * @param id_departement department id
     */
    public void setIdDepartement(Integer id_departement) {
        this.id_departement = id_departement;
    }

    /**
     * Gets the name of the department.
     *
     * @return department name
     */
    public String getNom() {
        return nom;
    }

    /**
     * Sets the name of the department.
     *
     * @param nom department name
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Gets the region to which this department belongs.
     *
     * @return associated region
     */
    public Region getRegion() {
        return region;
    }

    /**
     * Sets the region to which this department belongs.
     *
     * @param region associated region
     */
    public void setRegion(Region region) {
        this.region = region;
    }

    /**
     * Gets the list of stations in this department.
     *
     * @return list of stations
     */
    public List<Station> getStations() {
        return stations;
    }

    /**
     * Sets the list of stations in this department.
     *
     * @param stations list of stations
     */
    public void setStations(List<Station> stations) {
        this.stations = stations;
    }
}