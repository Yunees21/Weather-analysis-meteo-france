package project.meteo_sphere.UtilisateurTests;

import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import project.meteo_sphere.model.entities.Utilisateur;
import project.meteo_sphere.repositories.UtilisateurRepository;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
public class UtilisateurRepositoryTest {
    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Test
    void testFindById() {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setPrenom("John");
        utilisateur.setNom("Doe");
        utilisateur.setMail("john.doe@mail.test");
        utilisateur.setMotDePasse("trustN01");
        utilisateur.setRoleUtilisateur("ADMIN");
        entityManager.persistAndFlush(utilisateur);

        Optional<Utilisateur> found = utilisateurRepository.findById(utilisateur.getIdUtilisateur());
        Assertions.assertTrue(found.isPresent());
        Assertions.assertEquals("John", found.get().getPrenom());
        Assertions.assertEquals("Doe", found.get().getNom());
        Assertions.assertEquals("john.doe@mail.test", found.get().getMail());
        Assertions.assertEquals("ADMIN", found.get().getRoleUtilisateur());

        Optional<Utilisateur> not_found = utilisateurRepository.findById(999);
        Assertions.assertFalse(not_found.isPresent());
    }
}
