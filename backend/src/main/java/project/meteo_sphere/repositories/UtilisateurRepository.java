package project.meteo_sphere.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import io.micrometer.common.lang.NonNull;
import project.meteo_sphere.model.entities.Utilisateur;
import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {

    /**
     * Recherche un utilisateur à partir de son adresse mail/Id.
     * Retourne un Optional car l’utilisateur peut ne pas exister.
     */
    Optional<Utilisateur> findByMail(String mail);

    Optional<Utilisateur> findById(Integer id);

    boolean existsByMail(String mail);

    /**
     * Récupère la liste complète des utilisateurs.
     * 
     * @NonNull garantit que la méthode ne renverra jamais null (au pire une liste
     *          vide).
     */
    @NonNull
    List<Utilisateur> findAll();
}
