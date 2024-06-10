package cz.mendelu.ea.projectTimetables.domain.subject;


import cz.mendelu.ea.projectTimetables.utils.exceptions.NotFoundException;
import cz.mendelu.ea.projectTimetables.utils.response.ArrayResponse;
import cz.mendelu.ea.projectTimetables.utils.response.ObjectResponse;
import jakarta.validation.Valid;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.web.bind.annotation.*;

@ActiveProfiles("test")
@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Sql("/test-data/cleanup.sql")
@Sql("/test-data/base-data.sql")
public class SubjectIntegrationTest {

//    //
//    //- GET seznamy
//    @GetMapping(value = "", produces = "application/json")
//    @Valid
//    public ArrayResponse<SubjectResponse> getAllSubjects() {
//        return ArrayResponse.of(
//                subjectService.getAllSubjects(),
//                SubjectResponse::new
//        );
//    }
//
//    @GetMapping(value = "/{id}", produces = "application/json")
//    @Valid
//    public ObjectResponse<SubjectResponse> getSubjectById(@PathVariable Long id){
//        Subject subject = subjectService.getSubjectById(id).orElseThrow(NotFoundException::new);
//        return ObjectResponse.of(
//                subject,
//                SubjectResponse::new
//        );
//    }
//
//    @PostMapping(value = "", produces = "application/json")
//    @ResponseStatus(HttpStatus.CREATED)
//    @Valid
//    public ObjectResponse<SubjectResponse> createSubject(@RequestBody @Valid SubjectRequest subjectRequest){
//        Subject subject = new Subject();
//        subjectRequest.toSubject(subject, subjectService);
//        return ObjectResponse.of(
//                subject,
//                SubjectResponse::new
//        );
//    }
//
//    // todo DELETE Subject
//    //  potreba smazat takovy predmet i ze vsech navazanych rozvrhovych akci
////    @DeleteMapping("/{id}")
////    @ResponseStatus(HttpStatus.NO_CONTENT)
////    @Valid
////    public void deleteSubject(@PathVariable String id) {
////        // Delete the user in this method with the id.
////    }
}
