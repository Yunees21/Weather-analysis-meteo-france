package project.meteo_sphere.Model.Entities;

import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Represents a geographical region.
 */
@Entity
@Table(name = "REGION")
public class Region {

    @Id
    @Column(name = "id_region")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_region;

    @Column(name = "nom", unique = true)
    private String nom;

    @OneToMany(mappedBy = "region", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Departement> departements;

    /**
     * Default constructor.
     */
    public Region() {
    }

    /**
     * Gets the unique id of the region.
     *
     * @return region id
     */
    public Integer getIdRegion() {
        return id_region;
    }

    /**
     * Sets the unique id of the region.
     *
     * @param id_region region id
     */
    public void setIdRegion(Integer id_region) {
        this.id_region = id_region;
    }

    /**
     * Gets the name of the region.
     *
     * @return region name
     */
    public String getNom() {
        return nom;
    }

    /**
     * Sets the name of the region.
     *
     * @param nom region name
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Gets the list of departments associated with this region.
     *
     * @return list of departments
     */
    public List<Departement> getDepartements() {
        return departements;
    }

    /**
     * Sets the list of departments associated with this region.
     *
     * @param departements list of departments
     */
    public void setDepartements(List<Departement> departements) {
        this.departements = departements;
    }

    
    /**
     * ToString method
     * 
     * @return The entity as a string
     */
    @Override
    public String toString() {
        return "Region{" +
                "id_region=" + id_region +
                ", nom='" + nom + '\'' +
                ", departementsCount=" + (departements != null ? departements.size() : 0) +
                '}';
    }

}
