package project.meteo_sphere;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class MeteoSphereApplication {

	public static void main(String[] args) {
		SpringApplication.run(MeteoSphereApplication.class, args);
	}

}
