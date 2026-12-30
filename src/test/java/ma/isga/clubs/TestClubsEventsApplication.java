package ma.isga.clubs;

import org.springframework.boot.SpringApplication;

public class TestClubsEventsApplication {

	public static void main(String[] args) {
		SpringApplication.from(ClubsEventsApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
