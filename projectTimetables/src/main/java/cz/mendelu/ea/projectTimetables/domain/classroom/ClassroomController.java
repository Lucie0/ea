package cz.mendelu.ea.projectTimetables.domain.classroom;

import cz.mendelu.ea.projectTimetables.domain.purpose.PurposeService;
import cz.mendelu.ea.projectTimetables.domain.teacher.Teacher;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherRequest;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherResponse;
import cz.mendelu.ea.projectTimetables.domain.type.TypeService;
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
@RequestMapping("classrooms")
@Validated
@Tag(
        name = "Classrooms",
        description = "List of classroom available for planning schedule actions."
)
public class ClassroomController {
    // services
    private final ClassroomService classroomService;
    private final TypeService typeService;
    private final PurposeService purposeService;

    // constructor with autowired
    @Autowired
    public ClassroomController(
            ClassroomService classroomService,
            TypeService typeService,
            PurposeService purposeService
    ){
        this.classroomService = classroomService;
        this.typeService = typeService;
        this.purposeService = purposeService;
    }

    // endpoints
    //- GET seznamy
    @Operation(
            summary = "Get all classrooms",
            description = "Get all classrooms in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of classrooms")
    })
    @GetMapping(value = {"","/"}, produces = "application/json")
    @Valid
    public ArrayResponse<ClassroomResponse> getAllClassrooms() {
        return ArrayResponse.of(
                classroomService.getAllClassrooms(),
                ClassroomResponse::new,
                null
        );
    }

    @Operation(
            summary = "Get classroom by ID",
            description = "Get one classroom by ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Classroom by ID"),
            @ApiResponse(responseCode = "404", description = "Classroom not found")
    })
    @GetMapping(value = "/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<ClassroomResponse> getClassroomById(@PathVariable Long id){
        Classroom classroom = classroomService.getClassroomById(id).orElseThrow(() -> new NotFoundException("Classroom not found"));
        return ObjectResponse.of(
                classroom,
                ClassroomResponse::new
        );
    }

    @Operation(
            summary = "Post new classroom",
            description = "Create new classroom."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Classroom created"),
            @ApiResponse(responseCode = "404", description = "Purpose not found"),
            @ApiResponse(responseCode = "404", description = "Type not found")
    })
    @PostMapping(value = "", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    @Valid
    public ObjectResponse<ClassroomResponse> createClassroom(@RequestBody @Valid ClassroomRequest classroomRequest){
        Classroom classroom = new Classroom();
        classroomRequest.toClassroom(classroom, typeService, purposeService);
        return ObjectResponse.of(
                classroom,
                ClassroomResponse::new
        );
    }

//    DELETE Classroom
    @Operation(
            summary = "Delete classroom by ID",
            description = "Delete one classroom by ID and all connected schedule actions."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Classroom deleted")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteClassroom(@PathVariable Long id){
        classroomService.deleteClassroom(id);
    }

    @Operation(
            summary = "Put a classroom",
            description = "Update classroom by ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Classroom updated"),
            @ApiResponse(responseCode = "404", description = "Classroom not found"),
            @ApiResponse(responseCode = "404", description = "Purpose not found"),
            @ApiResponse(responseCode = "404", description = "Type not found")
    })
    @PutMapping(value = "/{id}", produces = "application/json")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Valid
    @Transactional
    public ObjectResponse<ClassroomResponse> updateClassroom(@PathVariable Long id, @RequestBody @Valid ClassroomRequest classroomRequest) {
        Classroom classroom = classroomService.getClassroomById(id)
                .orElseThrow(() -> new NotFoundException("Classroom not found"));
        classroomRequest.toClassroom(classroom, typeService, purposeService);

        classroomService.updateClassroom(id, classroom);

        return ObjectResponse.of(classroom, ClassroomResponse::new);
    }

    // dle jmena
    // dle typu
    // dle ucelu
}
