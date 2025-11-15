
package project.meteo_sphere.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import project.meteo_sphere.model.entities.Utilisateur;
import project.meteo_sphere.model.services.UtilisateurService;
import java.util.List;

/**
 * Contrôleur REST permettant de gérer les opérations CRUD sur les utilisateurs.
 * Il reçoit les requêtes HTTP (depuis le front-end ou une API) et délègue la
 * logique métier au service.
 */
@RestController
@RequestMapping("/utilisateurs") // Toutes les routes commenceront par /utilisateurs
public class UtilisateurController {

    // Injection automatique du service qui contient la logique métier
    @Autowired
    private UtilisateurService utilisateurService;

    // créer un nouvel utilisateur
    @PostMapping
    public Utilisateur add(@RequestBody Utilisateur utilisateur) {
        return utilisateurService.addUtilisateur(utilisateur);
    }

    // recupérer un utilisateur par son id
    @GetMapping("/{id}")
    public Utilisateur getById(@PathVariable Integer id) {
        return utilisateurService.getUtilisateurById(id);
    }

    // recupérer un utilisateur par son mail
    @GetMapping("/mail/{mail}")
    public Utilisateur getByMail(@PathVariable String mail) {
        return utilisateurService.getUtilisateurByMail(mail);
    }

    // recupérer tous les utilisateurs
    @GetMapping
    public List<Utilisateur> getAll() {
        return utilisateurService.getAllUtilisateurs();
    }

    // Modifier les informations d'un utilisateur
    @PutMapping("/{id}")
    public Utilisateur update(@PathVariable Integer id, @RequestBody Utilisateur utilisateur) {
        return utilisateurService.updateUtilisateur(id, utilisateur);
    }

    // Supprimer un utilisateur
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        utilisateurService.deleteUtilisateur(id);
        return "Utilisateur supprimé avec succès (ID : " + id + ")";
    }

    @GetMapping("/me")
    public Utilisateur getMe(Authentication authentication) {
        String mail = authentication.getName();
        return utilisateurService.getUtilisateurByMail(mail);
    }

    @PutMapping("/me")
    public Utilisateur updateMe(@RequestBody Utilisateur utilisateur, Authentication authentication) {
        String mail = authentication.getName(); 
        Utilisateur existing = utilisateurService.getUtilisateurByMail(mail);
        return utilisateurService.updateUtilisateur(existing.getIdUtilisateur(), utilisateur);
    }

}
