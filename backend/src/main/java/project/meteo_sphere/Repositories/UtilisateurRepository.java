package project.meteo_sphere.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import io.micrometer.common.lang.NonNull;
import project.meteo_sphere.Model.Entities.Utilisateur;
import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {

    Optional<Utilisateur> findByMail(String mail);
    Optional<Utilisateur> findById(Integer id);

    boolean existsByMail(String mail);

   @NonNull 
    List<Utilisateur> findAll();
}
