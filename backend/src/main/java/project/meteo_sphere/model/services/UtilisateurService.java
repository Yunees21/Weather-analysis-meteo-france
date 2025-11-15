package project.meteo_sphere.model.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import project.meteo_sphere.model.entities.Utilisateur;
import project.meteo_sphere.repositories.UtilisateurRepository;

/**
 * Service contenant la logique métier liée aux utilisateurs.
 * Sert d’intermédiaire entre le contrôleur et le repository.
 */
@Service
@RequiredArgsConstructor
public class UtilisateurService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    private final PasswordEncoder passwordEncoder;

    // Ajoute un nouvel utilisateur après vérification du mail
    public Utilisateur addUtilisateur(Utilisateur utilisateur) {
        if (utilisateurRepository.existsByMail(utilisateur.getMail())) {
            throw new IllegalArgumentException("Ce mail est déjà utilisé !");
        }
        utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
        return utilisateurRepository.save(utilisateur);
    }

    // Retourne tous les utilisateurs
    public List<Utilisateur> getAllUtilisateurs() {
        return utilisateurRepository.findAll();
    }

    // Récupère un utilisateur par son ID
    public Utilisateur getUtilisateurById(Integer id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé avec ID : " + id));
    }

    // Récupère un utilisateur par son mail
    public Utilisateur getUtilisateurByMail(String mail) {
        return utilisateurRepository.findByMail(mail)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé avec le mail : " + mail));
    }

    // Met à jour les infos d’un utilisateur existant
    public Utilisateur updateUtilisateur(Integer id, Utilisateur utilisateur) {
        Utilisateur existing = utilisateurRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable"));

        existing.setNom(utilisateur.getNom());
        existing.setPrenom(utilisateur.getPrenom());
        if (utilisateur.getMotDePasse() != null && !utilisateur.getMotDePasse().isEmpty()) {
            existing.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
        }

        return utilisateurRepository.save(existing);
    }

    // Supprime un utilisateur par son ID
    public void deleteUtilisateur(Integer id) {
        if (!utilisateurRepository.existsById(id)) {
            throw new IllegalArgumentException("Utilisateur non trouvé avec ID : " + id);
        }
        utilisateurRepository.deleteById(id);
    }
}
