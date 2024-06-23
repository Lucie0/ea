package cz.mendelu.ea.projectTimetables;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

// todo

//- GET prumerna vytizenost uceben
//- GET prumerny uvazek
//- GET spocitani uvazku ucitele


// integracni testy
// unit testy
// performance testy

@SpringBootApplication
@EnableCaching
public class ProjectTimetablesApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectTimetablesApplication.class, args);
	}

}
