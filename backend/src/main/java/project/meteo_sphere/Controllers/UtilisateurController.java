
package project.meteo_sphere.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import project.meteo_sphere.Model.Entities.Utilisateur;
import project.meteo_sphere.Model.Services.UtilisateurService;
import java.util.List;

@RestController
@RequestMapping("/utilisateurs")
public class UtilisateurController {

    @Autowired
    private UtilisateurService utilisateurService;

    @PostMapping
    public Utilisateur add(@RequestBody Utilisateur utilisateur) {
        return utilisateurService.addUtilisateur(utilisateur);
    }

    @GetMapping("/{id}")
    public Utilisateur getById(@PathVariable Integer id) {
        return utilisateurService.getUtilisateurById(id);
    }

    @GetMapping("/mail/{mail}")
    public Utilisateur getByMail(@PathVariable String mail) {
        return utilisateurService.getUtilisateurByMail(mail);
    }

    @GetMapping
    public List<Utilisateur> getAll() {
        return utilisateurService.getAllUtilisateurs();
    }

    @PutMapping("/{id}")
    public Utilisateur update(@PathVariable Integer id, @RequestBody Utilisateur utilisateur) {
        return utilisateurService.updateUtilisateur(id, utilisateur);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        utilisateurService.deleteUtilisateur(id);
        return "Utilisateur supprimé avec succès (ID : " + id + ")";
    }
}
