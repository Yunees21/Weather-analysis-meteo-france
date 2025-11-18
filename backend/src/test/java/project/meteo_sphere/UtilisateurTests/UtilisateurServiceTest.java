package project.meteo_sphere.UtilisateurTests;

import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import project.meteo_sphere.model.entities.Utilisateur;
import project.meteo_sphere.model.services.UtilisateurService;
import project.meteo_sphere.repositories.UtilisateurRepository;

@ExtendWith(MockitoExtension.class)
public class UtilisateurServiceTest {

    @Mock
    private UtilisateurRepository utilisateurRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UtilisateurService utilisateurService;

    @Test
    void testGetUtilisateurById() throws Exception {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setIdUtilisateur(1);
        utilisateur.setPrenom("John");
        utilisateur.setNom("Doe");
        utilisateur.setMail("john.doe@mail.test");
        utilisateur.setMotDePasse("trustN01");
        utilisateur.setRoleUtilisateur("ADMIN");

        Mockito.when(utilisateurRepository.findById(1)).thenReturn(Optional.of(utilisateur));

        Utilisateur result = utilisateurService.getUtilisateurById(1);
        Assertions.assertEquals(1, result.getIdUtilisateur());
        Assertions.assertEquals("John", result.getPrenom());
        Assertions.assertEquals("Doe", result.getNom());
        Assertions.assertEquals("john.doe@mail.test", result.getMail());
        Assertions.assertEquals("ADMIN", result.getRoleUtilisateur());

        Assertions.assertThrowsExactly(IllegalArgumentException.class, () -> {utilisateurService.getUtilisateurById(999);});
    }
}
