package project.meteo_sphere.StationTests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import project.meteo_sphere.Model.Entities.Station;
import project.meteo_sphere.Repositories.StationRepository;

import java.util.Optional;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
public class StationRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private StationRepository repository;

    @Test
    public void testFindById() {

        Station station = new Station();
        station.setNom("BELLEGARDE");
        entityManager.persistAndFlush(station);

        Optional<Station> found = repository.findById(station.getIdStation());
        Assertions.assertTrue(found.isPresent());
        Assertions.assertEquals("BELLEGARDE", found.get().getNom());

    }
}
