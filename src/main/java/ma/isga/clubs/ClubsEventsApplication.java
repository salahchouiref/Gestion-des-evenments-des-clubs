package ma.isga.clubs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ClubsEventsApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClubsEventsApplication.class, args);
	}

}
