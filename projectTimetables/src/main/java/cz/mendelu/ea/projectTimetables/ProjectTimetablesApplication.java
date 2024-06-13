package cz.mendelu.ea.projectTimetables;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// todo
// migrace na inicitalizaci DB
// Seeder

//- GET seznamy
//- GET rozvrh vyucujiciho
//- GET rozvrh ucebny
//- GET rozvrh predmetu
//
//- GET prumerna vytizenost uceben
//- GET prumerny uvazek
//- GET spocitani uvazku ucitele
//- GET volno v ucebne
//- GET volno vyucujiciho
//- GET soucet hodin u predmetu
//-- aritmeticke operace v jave, ne sql
//
//- POST novy ucitel OK
// - POST nova ucebna
//- POST novy predmet OK
//- POST nova rozvrhova akce
//
//- PUT update ucitel
//- PUT update ucebna
//- PUT update predmet
//- PUT update rozvrhova akce
//
//- DELETE ucitel
//- DELETE ucebna
//- DELETE predmet
//- DELETE rozvrhova akce

// integracni testy
// unit testy
// performance testy

@SpringBootApplication
public class ProjectTimetablesApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectTimetablesApplication.class, args);
	}

}
