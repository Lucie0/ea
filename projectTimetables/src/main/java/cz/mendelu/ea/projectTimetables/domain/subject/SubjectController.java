package cz.mendelu.ea.projectTimetables.domain.subject;

import cz.mendelu.ea.projectTimetables.utils.exceptions.NotFoundException;
import cz.mendelu.ea.projectTimetables.utils.response.ArrayResponse;
import cz.mendelu.ea.projectTimetables.utils.response.ObjectResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("subjects")
@Validated
@Tag(
        name = "Subjects",
        description = "List of subjects of classrooms."
)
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
    // tested
    @Operation(
            summary = "Get list of subjects",
            description = "Get list of subjects in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of subjects.")
    })
    @GetMapping(value = {"","/"}, produces = "application/json")
    @Valid
    public ArrayResponse<SubjectResponse> getAllSubjects() {
        return ArrayResponse.of(
                subjectService.getAllSubjects(),
                SubjectResponse::new,
                null
        );
    }

    // tested
    @Operation(
            summary = "Get subject by ID",
            description = "Get one subject by ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Subject by ID."),
            @ApiResponse(responseCode = "404", description = "Subject not found.")
    })
    @GetMapping(value = "/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<SubjectResponse> getSubjectById(@PathVariable Long id){
        Subject subject = subjectService.getSubjectById(id).orElseThrow(() -> new NotFoundException("Subject not found"));
        return ObjectResponse.of(
                subject,
                SubjectResponse::new
        );
    }

    // tested
    @Operation(
            summary = "Post new subject",
            description = "Create new subject."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Subject created."),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = "", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    @Valid
    public ObjectResponse<SubjectResponse> createSubject(@RequestBody @Valid SubjectRequest subjectRequest){
        Subject subject = new Subject();
        subjectRequest.toSubject(subject);

        return ObjectResponse.of(
                subjectService.createSubject(subject),
                SubjectResponse::new
        );
    }

    // tested
    @Operation(
            summary = "Put subject by ID",
            description = "Update one subject by ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Subject updated."),
            @ApiResponse(responseCode = "404", description = "Subject not found"),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = "/{id}", produces = "application/json")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Transactional
    public ObjectResponse<SubjectResponse> updateSubject(@PathVariable Long id, @RequestBody @Valid SubjectRequest subjectRequest) {
        Subject subject = subjectService.getSubjectById(id)
                .orElseThrow(() -> new NotFoundException("Subject not found"));
        subjectRequest.toSubject(subject);

        return ObjectResponse.of(
                subjectService.updateSubject(id, subject),
                SubjectResponse::new);
    }

    // DELETE Subject
    //tested
    @Operation(
            summary = "Delete subject by ID",
            description = "Delete one subject by ID and all connected schedule actions."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Subject deleted.")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);
    }

}
