package project.meteo_sphere.Model.Entities;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;

/**
 * Représente un utilisateur dans l'application.
 * Cette classe est mappée à la table "UTILISATEUR" en base de données.
 * Elle contient les informations de base : nom, prénom, mail et mot de passe.
 */

@Entity
@Table(name = "UTILISATEUR")
public class Utilisateur {

    // --- Identifiant unique de l'utilisateur ---
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_utilisateur")
    private Integer id_utilisateur;

    // --- Informations personnelles ---
    @Column(name = "nom")
    private String nom;

    @Column(name = "prenom")
    private String prenom;

    // --- Adresse e-mail (unique et obligatoire) ---

    @Column(name = "mail", unique = true, nullable = false)
    private String mail;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "mot_de_passe", nullable = false)
    private String motDePasse;

    @Column(name = "role_utilisateur")
    private String roleUtilisateur;

    // Getters & setters
    public String getRoleUtilisateur() {
        return roleUtilisateur;
    }

    public void setRoleUtilisateur(String roleUtilisateur) {
        this.roleUtilisateur = roleUtilisateur;
    }

    public Integer getIdUtilisateur() {
        return id_utilisateur;
    }

    public void setIdUtilisateur(Integer id_utilisateur) {
        this.id_utilisateur = id_utilisateur;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    // --- toString() : utile pour afficher les infos de l'utilisateur dans les logs
    // ---

    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id_utilisateur +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", mail='" + mail + '\'' +
                '}';
    }

}
