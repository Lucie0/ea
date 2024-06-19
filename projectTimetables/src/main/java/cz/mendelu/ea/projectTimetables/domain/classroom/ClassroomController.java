package cz.mendelu.ea.projectTimetables.domain.classroom;

import cz.mendelu.ea.projectTimetables.domain.purpose.PurposeService;
import cz.mendelu.ea.projectTimetables.domain.teacher.Teacher;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherRequest;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherResponse;
import cz.mendelu.ea.projectTimetables.domain.type.TypeService;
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
@RequestMapping("classrooms")
@Validated
public class ClassroomController {
    // services
    private final ClassroomService classroomService;
    private final TypeService typeService;
    private final PurposeService purposeService;

    // constructor with autowired
    @Autowired
    public ClassroomController(ClassroomService classroomService, TypeService typeService, PurposeService purposeService){
        this.classroomService = classroomService;
        this.typeService = typeService;
        this.purposeService = purposeService;
    }

    // endpoints
    //- GET seznamy
    @GetMapping(value = {"","/"}, produces = "application/json")
    @Valid
    public ArrayResponse<ClassroomResponse> getAllClassrooms() {
        return ArrayResponse.of(
                classroomService.getAllClassrooms(),
                ClassroomResponse::new
        );
    }

    @GetMapping(value = "/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<ClassroomResponse> getClassroomById(@PathVariable Long id){
        Classroom classroom = classroomService.getClassroomById(id).orElseThrow(() -> new NotFoundException("Classroom not found"));
        return ObjectResponse.of(
                classroom,
                ClassroomResponse::new
        );
    }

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


    // todo DELETE Classroom
    //  potreba smazat takovou ucebnu i ze vsech navazanych rozvrhovych akci
//    @DeleteMapping("/{id}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    @Valid
//    public void deleteClassroom(@PathVariable String id) {
//        // Delete the user in this method with the id.
//    }

    // todo test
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
