package project.meteo_sphere.RegionTests;

import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import project.meteo_sphere.Model.Entities.Region;
import project.meteo_sphere.Repositories.RegionRepository;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class RegionRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private RegionRepository regionRepository;

    @Test
    void testFindById() {
        Region region = new Region();
        region.setNom("Occitanie");
        entityManager.persistAndFlush(region);

        Optional<Region> found = regionRepository.findById(region.getIdRegion());
        Assertions.assertTrue(found.isPresent());
        Assertions.assertEquals("Occitanie", found.get().getNom());

        Optional<Region> notFound = regionRepository.findById(999);
        Assertions.assertFalse(notFound.isPresent());
    }


    @Test
    void testFindByNom() {
        Region region = new Region();
        region.setNom("Occitanie");
        entityManager.persistAndFlush(region);

        Optional<Region> found = regionRepository.findByNom("Occitanie");
        Assertions.assertTrue(found.isPresent());
        Assertions.assertEquals("Occitanie", found.get().getNom());

        Optional<Region> notFound = regionRepository.findByNom("Inexistante");
        Assertions.assertFalse(notFound.isPresent());

    }
}