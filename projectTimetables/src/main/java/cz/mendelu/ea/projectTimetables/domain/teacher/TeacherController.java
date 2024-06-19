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

    // todo DELETE Teacher
    //  potreba smazat takovy predmet i ze vsech navazanych rozvrhovych akci
//    @DeleteMapping("/{id}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    @Valid
//    public void deleteTeacher(@PathVariable String id) {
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
