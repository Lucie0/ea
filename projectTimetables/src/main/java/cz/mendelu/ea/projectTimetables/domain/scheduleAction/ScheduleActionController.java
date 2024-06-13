package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import cz.mendelu.ea.projectTimetables.domain.classroom.ClassroomService;
import cz.mendelu.ea.projectTimetables.domain.purpose.PurposeResponse;
import cz.mendelu.ea.projectTimetables.domain.purpose.PurposeService;
import cz.mendelu.ea.projectTimetables.domain.subject.SubjectResponse;
import cz.mendelu.ea.projectTimetables.domain.subject.SubjectService;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherService;
import cz.mendelu.ea.projectTimetables.utils.exceptions.NotFoundException;
import cz.mendelu.ea.projectTimetables.utils.response.ArrayResponse;
import cz.mendelu.ea.projectTimetables.utils.response.ObjectResponse;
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
    @GetMapping(value = {"","/"}, produces = "application/json")
    @Valid
    public ArrayResponse<ScheduleActionResponse> getAllScheduleActions() {
        return ArrayResponse.of(
                scheduleActionService.getAllScheduleActions(),
                ScheduleActionResponse::new
        );
    }

    @GetMapping(value = "{id}", produces = "application/json")
    @Valid
    public ObjectResponse<ScheduleActionResponse> getById(@PathVariable Long id) {
        return ObjectResponse.of(
                scheduleActionService.getById(id).orElseThrow(NotFoundException::new),
                ScheduleActionResponse::new
        );
    }

    @PostMapping(value = {"", "/"}, produces = "application/json")
    @Valid
    @ResponseStatus(HttpStatus.CREATED)
    public ObjectResponse<ScheduleActionResponse> createNew(@RequestBody @Valid ScheduleActionRequest scheduleActionRequest){
        ScheduleAction scheduleAction = new ScheduleAction();
        scheduleActionRequest.toScheduleAction(scheduleAction, classroomService, subjectService, teacherService);

        System.out.println(scheduleAction);
        ScheduleAction sa = scheduleActionService.createScheduleAction(scheduleAction);
        System.out.println(sa);

        return ObjectResponse.of(
                sa,
                ScheduleActionResponse::new);

    }

    // @PostMapping(value = "", produces = "application/json")
    //    @ResponseStatus(HttpStatus.CREATED)
    //    @Valid
    //    public ObjectResponse<UserResponse> createUser(@RequestBody @Valid UserRequest userRequest) {
    //        User user = new User();
    //        userRequest.toUser(user, accountService);
    //
    //        userService.createUser(user);
    //
    //        return ObjectResponse.of(user, UserResponse::new);
    //    }
}
