package cz.mendelu.ea.projectTimetables.domain.teacher;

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
@RequestMapping("teachers")
@Validated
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
    @GetMapping(value = "", produces = "application/json")
    @Valid
    public ArrayResponse<TeacherResponse> getAllTeachers() {
        return ArrayResponse.of(
                teacherService.getAllTeachers(),
                TeacherResponse::new
        );
    }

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

    // todo test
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

//    // todo DELETE Teacher
//    //  potreba smazat takovy predmet i ze vsech navazanych rozvrhovych akci
    //todo test
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
    }
}
