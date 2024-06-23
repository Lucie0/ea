package cz.mendelu.ea.projectTimetables.domain.teacher;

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
@RequestMapping("teachers")
@Validated
@Tag(
        name = "Teachers",
        description = "List of teachers of classrooms."
)
public class TeacherController {
    // services
    private final TeacherService teacherService;

    // constructor with autowired
    @Autowired
    public TeacherController(TeacherService teacherService){
        this.teacherService = teacherService;
    }

    // endpoints
    //- GET seznamy
    //tested
    @Operation(
            summary = "Get list of teachers",
            description = "Get list of teachers in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of teachers.")
    })
    @GetMapping(value = "", produces = "application/json")
    @Valid
    public ArrayResponse<TeacherResponse> getAllTeachers() {
        return ArrayResponse.of(
                teacherService.getAllTeachers(),
                TeacherResponse::new,
                null
        );
    }

    //tested
    @Operation(
            summary = "Get teacher by ID",
            description = "Get one teacher by ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Teacher by ID."),
            @ApiResponse(responseCode = "404", description = "Teacher not found.")
    })
    @GetMapping(value = "/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<TeacherResponse> getTeacherById(@PathVariable Long id){
        Teacher teacher = teacherService.getTeacherById(id).orElseThrow(() -> new NotFoundException("Teacher not found"));
        return ObjectResponse.of(
                teacher,
                TeacherResponse::new
        );
    }

    //- POST novy ucitel
    //tested
    @Operation(
            summary = "Post new teacher",
            description = "Create new teacher."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Teacher created."),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = {"","/"}, produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    @Valid
    public ObjectResponse<TeacherResponse> createTeacher(@RequestBody @Valid TeacherRequest teacherRequest){
        Teacher teacher = new Teacher();
        teacherRequest.toTeacher(teacher);

        return ObjectResponse.of(
                teacherService.createTeacher(teacher),
                TeacherResponse::new
        );
    }

    // tested
    @Operation(
            summary = "Put teacher by ID",
            description = "Update one teacher by ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Teacher updated.")
    })
    @PutMapping(value = "/{id}", produces = "application/json")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Valid
    @Transactional
    public ObjectResponse<TeacherResponse> updateTeacher(@PathVariable Long id, @RequestBody @Valid TeacherRequest teacherRequest) {
        Teacher teacher = teacherService.getTeacherById(id)
                .orElseThrow(() -> new NotFoundException("Teacher not found"));
        teacherRequest.toTeacher(teacher);

        return ObjectResponse.of(
                teacherService.updateTeacher(id, teacher),
                TeacherResponse::new);
    }

//    // DELETE Teacher
    // tested
    @Operation(
            summary = "Delete teacher by ID",
            description = "Delete one teacher by ID and all connected schedule actions."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Teacher deleted.")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
    }
}
