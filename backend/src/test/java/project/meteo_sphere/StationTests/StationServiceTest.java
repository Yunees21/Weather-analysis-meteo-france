package project.meteo_sphere.StationTests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import project.meteo_sphere.Model.Entities.Station;
import project.meteo_sphere.Model.Services.Station.StationService;
import project.meteo_sphere.Repositories.StationRepository;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@ExtendWith(MockitoExtension.class)
public class StationServiceTest
{

    @Mock
    private StationRepository repository;


    @InjectMocks
    private StationService service;

    @Test
    void testFindByStationId() throws Exception
    {
        Station station = new Station();
        station.setIdStation(3);
        station.setNom("BALAN");

        Mockito.when(repository.findById(3)).thenReturn(Optional.of(station));

        CompletableFuture<Station> result = service.findByStationId(3);

        Assertions.assertEquals("BALAN", result.get().getNom());
    }

}
