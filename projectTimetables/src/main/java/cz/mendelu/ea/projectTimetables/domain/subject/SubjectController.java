package cz.mendelu.ea.projectTimetables.domain.subject;

import cz.mendelu.ea.projectTimetables.utils.exceptions.NotFoundException;
import cz.mendelu.ea.projectTimetables.utils.response.ArrayResponse;
import cz.mendelu.ea.projectTimetables.utils.response.ObjectResponse;
import jakarta.transaction.Transactional;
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
    @GetMapping(value = {"","/"}, produces = "application/json")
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
        Subject subject = subjectService.getSubjectById(id).orElseThrow(() -> new NotFoundException("Subject not found"));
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

        return ObjectResponse.of(
                subjectService.createSubject(subject),
                SubjectResponse::new
        );
    }

    //todo test
    @PutMapping(value = "/{id}", produces = "application/json")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Valid
    @Transactional
    public ObjectResponse<SubjectResponse> updateSubject(@PathVariable Long id, @RequestBody @Valid SubjectRequest subjectRequest) {
        Subject subject = subjectService.getSubjectById(id)
                .orElseThrow(() -> new NotFoundException("Subject not found"));
        subjectRequest.toSubject(subject, subjectService);

        return ObjectResponse.of(
                subjectService.updateSubject(id, subject),
                SubjectResponse::new);
    }

    // todo DELETE Subject
    //  potreba smazat takovy predmet i ze vsech navazanych rozvrhovych akci
//    @DeleteMapping("/{id}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    @Valid
//    public void deleteSubject(@PathVariable String id) {
//        // Delete the user in this method with the id.
//    }

}
