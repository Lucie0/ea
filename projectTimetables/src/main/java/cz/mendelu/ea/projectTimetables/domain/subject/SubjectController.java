package cz.mendelu.ea.projectTimetables.domain.subject;

import cz.mendelu.ea.projectTimetables.utils.exceptions.NotFoundException;
import cz.mendelu.ea.projectTimetables.utils.response.ArrayResponse;
import cz.mendelu.ea.projectTimetables.utils.response.ObjectResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("subjects")
@Validated
public class SubjectController {

    // services
    private final SubjectService subjectService;

    // constructor with autowired
    @Autowired
    public SubjectController (SubjectService subjectService){
        this.subjectService = subjectService;
    }

    // endpoints
    //- GET seznamy
    @GetMapping(value = "", produces = "application/json")
    @Valid
    public ArrayResponse<SubjectResponse> getAllSubjects() {
        return ArrayResponse.of(
                subjectService.getAllSubjects(),
                SubjectResponse::new
        );
    }

    @GetMapping(value = "/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<SubjectResponse> getSubjectById(@PathVariable Long id){
        Subject subject = subjectService.getSubjectById(id).orElseThrow(NotFoundException::new);
        return ObjectResponse.of(
                subject,
                SubjectResponse::new
        );
    }

    @PostMapping(value = "", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    @Valid
    public ObjectResponse<SubjectResponse> createSubject(@RequestBody @Valid SubjectRequest subjectRequest){
        Subject subject = new Subject();
        subjectRequest.toSubject(subject, subjectService);
        Subject newS = subjectService.createSubject(subject);

        return ObjectResponse.of(
                newS,
                SubjectResponse::new
        );
    }

    // todo DELETE Subject
    //  potreba smazat takovy predmet i ze vsech navazanych rozvrhovych akci
//    @DeleteMapping("/{id}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    @Valid
//    public void deleteSubject(@PathVariable String id) {
//        // Delete the user in this method with the id.
//    }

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
