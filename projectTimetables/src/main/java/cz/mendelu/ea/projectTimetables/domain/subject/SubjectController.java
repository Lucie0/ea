package cz.mendelu.ea.projectTimetables.domain.subject;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("subjects")
@Validated
public class SubjectController {

    // services

    // constructor with autowired

    // endpoints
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
    //- POST novy ucitel
    //- POST nova ucebna
    //- POST novy predmet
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

}
