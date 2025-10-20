package project.meteo_sphere.Model.Entities;

import jakarta.persistence.*;
import java.util.List;

import org.springframework.data.geo.Point;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Represents a weather station.
 */
@Entity
@Table(name = "STATION")
public class Station {

    @Id
    @Column(name = "id_station")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_station;

    @Column(name = "num_poste", length = 8)
    private String num_poste;

    @Column(name = "nom")
    private String nom;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    @Column(name = "altitude")
    private Integer altitude;

    @Column(name = "geom", columnDefinition = "geometry(Point,4326)")
    private Point geom;

    @ManyToOne
    @JoinColumn(name = "id_departement", nullable = false)
    private Departement departement;

    @OneToMany(mappedBy = "station", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Observation> observations;

    /**
     * Default constructor.
     */
    public Station() {
    }

    /**
     * 
     * @return
     */
    /**
     * Gets the id of the station.
     *
     * @return the station's id
     */
    public Integer getIdStation() {
        return id_station;
    }

    /**
     * Sets the unique id of the station.
     *
     * @param id_station the station's id
     */
    public void setIdStation(Integer id_station) {
        this.id_station = id_station;
    }

    /**
     * Gets the station's post number.
     *
     * @return the post number
     */
    public String getNumPoste() {
        return num_poste;
    }

    /**
     * Sets the station's post number.
     *
     * @param num_poste the post number
     */
    public void setNumPoste(String num_poste) {
        this.num_poste = num_poste;
    }

    /**
     * Gets the station's name.
     *
     * @return the station name
     */
    public String getNom() {
        return nom;
    }

    /**
     * Sets the station's name.
     *
     * @param nom the station name
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Gets the station's latitude coordinate.
     *
     * @return latitude value
     */
    public Double getLatitude() {
        return latitude;
    }

    /**
     * Sets the station's latitude coordinate.
     *
     * @param latitude latitude value
     */
    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    /**
     * Gets the station's longitude coordinate.
     *
     * @return longitude value
     */
    public Double getLongitude() {
        return longitude;
    }

    /**
     * Sets the station's longitude coordinate.
     *
     * @param longitude longitude value
     */
    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    /**
     * Gets the station's altitude.
     *
     * @return altitude value
     */
    public Integer getAltitude() {
        return altitude;
    }

    /**
     * Sets the station's altitude.
     *
     * @param altitude altitude value
     */
    public void setAltitude(Integer altitude) {
        this.altitude = altitude;
    }

    /**
     * Gets the department to which this station belongs.
     *
     * @return the associated department
     */
    public Departement getDepartement() {
        return departement;
    }

    /**
     * Sets the department to which this station belongs.
     *
     * @param departement the associated department
     */
    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    /**
     * Gets the list of observations recorded at this station.
     *
     * @return list of observations
     */
    public List<Observation> getObservations() {
        return observations;
    }

    /**
     * Sets the list of observations recorded at this station.
     *
     * @param observations list of observations
     */
    public void setObservations(List<Observation> observations) {
        this.observations = observations;
    }

    public Point getGeom() {
        return geom;
    }

    public void setGeom(Point geom) {
        this.geom = geom;
    }
}