package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import cz.mendelu.ea.projectTimetables.domain.classroom.Classroom;
import cz.mendelu.ea.projectTimetables.domain.classroom.ClassroomService;
import cz.mendelu.ea.projectTimetables.domain.freeTime.FreeTimeResponse;
import cz.mendelu.ea.projectTimetables.domain.subject.Subject;
import cz.mendelu.ea.projectTimetables.domain.subject.SubjectService;
import cz.mendelu.ea.projectTimetables.domain.teacher.Teacher;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherService;
import cz.mendelu.ea.projectTimetables.domain.workload.WorkloadResponse;
import cz.mendelu.ea.projectTimetables.utils.exceptions.NotFoundException;
import cz.mendelu.ea.projectTimetables.utils.response.ArrayResponse;
import cz.mendelu.ea.projectTimetables.utils.response.ObjectResponse;
import jakarta.annotation.Nullable;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("scheduleActions")
@Validated
public class ScheduleActionController {
    // services
    private final ScheduleActionService scheduleActionService;
    private final ClassroomService classroomService;
    private final SubjectService subjectService;
    private final TeacherService teacherService;

    // constructor with autowired
    @Autowired
    public ScheduleActionController(ScheduleActionService scheduleActionService,
                                    ClassroomService classroomService,
                                    SubjectService subjectService,
                                    TeacherService teacherService){
        this.scheduleActionService = scheduleActionService;
        this.subjectService = subjectService;
        this.classroomService = classroomService;
        this.teacherService = teacherService;
    }

    // endpoints
    // tested
    @GetMapping(value = {"","/"}, produces = "application/json")
    @Valid
    public ArrayResponse<ScheduleActionResponse> getAllScheduleActions() {
        return ArrayResponse.of(
                scheduleActionService.getAllScheduleActions(),
                ScheduleActionResponse::new
        );
    }

    //tested
    @GetMapping(value = "{id}", produces = "application/json")
    @Valid
    public ObjectResponse<ScheduleActionResponse> getById(@PathVariable Long id) {
        return ObjectResponse.of(
                scheduleActionService.getById(id).orElseThrow(() -> new NotFoundException("Schedule action not found")),
                ScheduleActionResponse::new
        );
    }

    // todo test
    @PutMapping(value = "/{id}", produces = "application/json")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Valid
    @Transactional
    public ObjectResponse<ScheduleActionResponse> updateClassroom(@PathVariable Long id, @RequestBody @Valid ScheduleActionRequest scheduleActionRequest) {
        ScheduleAction scheduleAction = scheduleActionService.getById(id)
                .orElseThrow(() -> new NotFoundException("ScheduleAction not found"));
        scheduleActionRequest.toScheduleAction(scheduleAction, classroomService, subjectService, teacherService);

        return ObjectResponse.of(
                scheduleActionService.updateScheduleAction(id, scheduleAction),
                ScheduleActionResponse::new);
    }

    // DELETE scheduleAction
    // todo test
    @DeleteMapping(value = "/{id}", produces = "application/json")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteScheduleAction(@PathVariable Long id) {
        scheduleActionService.deleteScheduleAction(id);
    }

    //tested
    @PostMapping(value = {"", "/"}, produces = "application/json")
    @Valid
    @ResponseStatus(HttpStatus.CREATED)
    public ObjectResponse<ScheduleActionResponse> createNew(@RequestBody @Valid ScheduleActionRequest scheduleActionRequest){
        ScheduleAction scheduleAction = new ScheduleAction();
        scheduleActionRequest.toScheduleAction(scheduleAction, classroomService, subjectService, teacherService);

        ScheduleAction sa = scheduleActionService.createScheduleAction(scheduleAction);

        return ObjectResponse.of(
                sa,
                ScheduleActionResponse::new);

    }

    //tested
    @GetMapping(value = "/byTeacherId/{teacherId}", produces = "application/json")
    @Valid
    public ArrayResponse<ScheduleActionResponse> getByTeacherId(@PathVariable Long teacherId) {

        return ArrayResponse.of(
                scheduleActionService.getScheduleActionByTeacherId(teacherId),
                ScheduleActionResponse::new
        );
    }

    //tested
    @GetMapping(value = "/byClassroomId/{classroomId}", produces = "application/json")
    @Valid
    public ArrayResponse<ScheduleActionResponse> getByClassroomId(@PathVariable Long classroomId) {

        return ArrayResponse.of(
                scheduleActionService.getScheduleActionByClassroomId(classroomId),
                ScheduleActionResponse::new
        );
    }

    // tested
    @GetMapping(value = "/bySubjectId/{subjectId}", produces = "application/json")
    @Valid
    public ArrayResponse<ScheduleActionResponse> getBySubjectId(@PathVariable Long subjectId) {

        return ArrayResponse.of(
                scheduleActionService.getScheduleActionBySubjectId(subjectId),
                ScheduleActionResponse::new
        );
    }

    // todo average (as variable) workload of teachers
    //tested
    @GetMapping(value = "/workload/teacher/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<WorkloadResponse> getTeacherWorkload(@PathVariable Long id){
        Teacher t = teacherService.getTeacherById(id).orElseThrow(() -> new NotFoundException("Teacher not found"));

        String workload = scheduleActionService.getWorkloadOfTeacher(id);
        return ObjectResponse.of(
                workload,
                WorkloadResponse::new
        );
    }

    // todo average worklaod of classroom
    //tested
    @GetMapping(value = "/workload/classroom/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<WorkloadResponse> getClassroomWorkload(@PathVariable Long id){
        Classroom c = classroomService.getClassroomById(id).orElseThrow(() -> new NotFoundException("Classroom not found"));

        String workload = scheduleActionService.getWorkloadOfClassroom(id);
        return ObjectResponse.of(
                workload,
                WorkloadResponse::new
        );
    }

    // todo average workload of subject
    //tested
    @GetMapping(value = "/workload/subject/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<WorkloadResponse> getSubjectWorkload(@PathVariable Long id){
        Subject s = subjectService.getSubjectById(id).orElseThrow(() -> new NotFoundException(("Subject not found")));

        String workload = scheduleActionService.getWorkloadOfSubject(id);
        return ObjectResponse.of(
                workload,
                WorkloadResponse::new
        );
    }

    //tested
    @GetMapping(value = "/freetime/classroom/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<FreeTimeResponse> getClassroomFreeTime(
            @PathVariable Long id,
            @RequestParam("numOfDay") @Nullable Integer numOfDay
    ){
        return ObjectResponse.of(
                scheduleActionService.getFreeTimeOfClassroomByDay(id, numOfDay),
                FreeTimeResponse::new
        );
    }

    //tested
    @GetMapping(value = "/freetime/teacher/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<FreeTimeResponse> getTeacherFreeTime(
            @PathVariable Long id,
            @RequestParam("numOfDay") @Nullable Integer numOfDay
    ){
        return ObjectResponse.of(
                scheduleActionService.getFreeTimeOfTeacherByDay(id, numOfDay),
                FreeTimeResponse::new
        );
    }
}
