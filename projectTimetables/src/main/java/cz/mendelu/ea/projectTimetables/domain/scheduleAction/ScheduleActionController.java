package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import cz.mendelu.ea.projectTimetables.config.Principal;
import cz.mendelu.ea.projectTimetables.config.PrincipalFactory;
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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Nullable;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("scheduleActions")
@Validated
@Tag(
        name = "Schedule Actions",
        description = "List of schedule actions."
)
public class ScheduleActionController {
    // services
    private final ScheduleActionService scheduleActionService;
    private final ClassroomService classroomService;
    private final SubjectService subjectService;
    private final TeacherService teacherService;
    private final PrincipalFactory principalFactory;

    // constructor with autowired
    @Autowired
    public ScheduleActionController(
            ScheduleActionService scheduleActionService,
            ClassroomService classroomService,
            SubjectService subjectService,
            TeacherService teacherService,
            PrincipalFactory principalFactory
    ){
        this.scheduleActionService = scheduleActionService;
        this.subjectService = subjectService;
        this.classroomService = classroomService;
        this.teacherService = teacherService;
        this.principalFactory = principalFactory;
    }

    // endpoints
    // tested
    @Operation(
            summary = "Get all schedule actions",
            description = "Get all schedule actions in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of schedule actions")
    })
    @GetMapping(value = {"","/"}, produces = "application/json")
    @Valid
    @Cacheable("scheduleActions")
    public ArrayResponse<ScheduleActionResponse> getAllScheduleActions() {

        List<ScheduleAction> list = scheduleActionService.getAllScheduleActions();
        return ArrayResponse.of(
                list,
                ScheduleActionResponse::new,
                Map.of(
                        "averageDurationOfEvent",
                        DurationFormatUtils.formatDuration(scheduleActionService.getAverageDurationOfEvent(list).toMillis(), "HH:mm:ss", true),
                        "totalHours",
                        DurationFormatUtils.formatDuration(scheduleActionService.getTotalHours(list).toMillis(), "HH:mm:ss", true)
                )
        );
    }

    //tested
    @Operation(
            summary = "Get schedule action by ID",
            description = "Get one schedule action by ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Schedule action by ID"),
            @ApiResponse(responseCode = "404", description = "Schedule action not found"),
    })
    @GetMapping(value = "{id}", produces = "application/json")
    @Valid
    public ObjectResponse<ScheduleActionResponse> getById(@PathVariable Long id) {
        return ObjectResponse.of(
                scheduleActionService.getById(id).orElseThrow(() -> new NotFoundException("ScheduleAction not found")),
                ScheduleActionResponse::new
        );
    }

    // tested
    @Operation(
            summary = "Put schedule action",
            description = "Update schedule action by ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Schedule action updated"),
            @ApiResponse(responseCode = "404", description = "ScheduleAction not found"),
            @ApiResponse(responseCode = "400", description = "Classroom not found"),
            @ApiResponse(responseCode = "400", description = "Teacher not found"),
            @ApiResponse(responseCode = "400", description = "Subject not found"),
            @ApiResponse(responseCode = "400", description = "Variable timeFrom must be before timeTo."),
    })
    @PutMapping(value = "/{id}", produces = "application/json")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Transactional
    public ObjectResponse<ScheduleActionResponse> updateClassroom(@PathVariable Long id, @RequestBody @Valid ScheduleActionRequest scheduleActionRequest) {
        ScheduleAction scheduleAction1 = scheduleActionService.getById(id)
                .orElseThrow(() -> new NotFoundException("ScheduleAction not found"));
        ScheduleAction scheduleAction = new ScheduleAction();
        scheduleActionRequest.toScheduleAction(scheduleAction, classroomService, subjectService, teacherService);

        return ObjectResponse.of(
                scheduleActionService.updateScheduleAction(id, scheduleAction),
                ScheduleActionResponse::new);
    }

    // DELETE scheduleAction
    // tested
    @Operation(
            summary = "Delete schedule action by ID",
            description = "Delete one schedule action by ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Schedule action deleted")
    })
    @DeleteMapping(value = "/{id}", produces = "application/json")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteScheduleAction(
            @PathVariable Long id,
            @AuthenticationPrincipal Jwt jwt
    ) {
        Principal principal = principalFactory.of(jwt);
        System.out.println("Current user: " + principal.getName());

        scheduleActionService.deleteScheduleAction(id);
    }

    //tested
    @Operation(
            summary = "Post new schedule action",
            description = "Create new schedule action."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Schedue action created"),
            @ApiResponse(responseCode = "400", description = "Attached classroom not found"),
            @ApiResponse(responseCode = "400", description = "Attached teacher not found"),
            @ApiResponse(responseCode = "400", description = "Attached subject not found"),
            @ApiResponse(responseCode = "400", description = "Variable timeFrom must be before timeTo.")
    })
    @PostMapping(value = {"", "/"}, produces = "application/json")
    @Valid
    @ResponseStatus(HttpStatus.CREATED)
    @CacheEvict(value = "scheduleActions")
    public ObjectResponse<ScheduleActionResponse> createNew(
            @RequestBody @Valid ScheduleActionRequest scheduleActionRequest,
            @AuthenticationPrincipal Jwt jwt
    ){
        Principal principal = principalFactory.of(jwt);
        System.out.println("Current user: " + principal.getName());

        ScheduleAction scheduleAction = new ScheduleAction();
        scheduleActionRequest.toScheduleAction(scheduleAction, classroomService, subjectService, teacherService);

        ScheduleAction sa = scheduleActionService.createScheduleAction(scheduleAction);

        return ObjectResponse.of(
                sa,
                ScheduleActionResponse::new);

    }

    //tested
    @Operation(
            summary = "Get schedule actions by teacher ID",
            description = "Get all schedule actions of the teacher in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of schedule actions of teacher with ID")
    })
    @GetMapping(value = "/by-teacher-id/{teacherId}", produces = "application/json")
    @Valid
    public ArrayResponse<ScheduleActionResponse> getByTeacherId(@PathVariable Long teacherId) {

        return ArrayResponse.of(
                scheduleActionService.getScheduleActionByTeacherId(teacherId),
                ScheduleActionResponse::new,
                null
        );
    }

    //tested
    @Operation(
            summary = "Get schedule actions by classroom ID",
            description = "Get all schedule actions of the classroom in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of schedule actions of classroom with ID")
    })
    @GetMapping(value = "/by-classroom-id/{classroomId}", produces = "application/json")
    @Valid
    public ArrayResponse<ScheduleActionResponse> getByClassroomId(@PathVariable Long classroomId) {

        return ArrayResponse.of(
                scheduleActionService.getScheduleActionByClassroomId(classroomId),
                ScheduleActionResponse::new,
                null
        );
    }

    // tested
    @Operation(
            summary = "Get schedule actions by subject ID",
            description = "Get all schedule actions of the subject in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of schedule actions of subject with ID")
    })
    @GetMapping(value = "/by-subject-id/{subjectId}", produces = "application/json")
    @Valid
    public ArrayResponse<ScheduleActionResponse> getBySubjectId(@PathVariable Long subjectId) {

        return ArrayResponse.of(
                scheduleActionService.getScheduleActionBySubjectId(subjectId),
                ScheduleActionResponse::new,
                null
        );
    }

    // to do average (as variable) workload of teachers
    //tested
    @Operation(
            summary = "Get workload of teacher by teacherID",
            description = "Get workload of the teacher in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Workload of teacher with ID"),
            @ApiResponse(responseCode = "404", description = "Teacher not found")
    })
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

    // to do average worklaod of classroom
    //tested
    @Operation(
            summary = "Get workload of classroom by classroomID",
            description = "Get workload of the classroom in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Workload of classroom with ID"),
            @ApiResponse(responseCode = "404", description = "Classroom not found")
    })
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

    //tested
    @Operation(
            summary = "Get workload of subject by subjectID",
            description = "Get workload of the subject in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Workload of subject with ID"),
            @ApiResponse(responseCode = "404", description = "Subject not found")
    })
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
    @Operation(
            summary = "Get free time of classroom by classroomID",
            description = "Get list of free times of the classroom in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of free times of classroom with ID"),
            @ApiResponse(responseCode = "404", description = "Classroom not found")
    })
    @GetMapping(value = "/freetime/classroom/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<FreeTimeResponse> getClassroomFreeTime(
            @PathVariable Long id,
            @RequestParam("numOfDay") @Nullable Integer numOfDay
    ){
        Classroom c = classroomService.getClassroomById(id).orElseThrow(() -> new NotFoundException("Classroom not found"));
        return ObjectResponse.of(
                scheduleActionService.getFreeTimeOfClassroomByDay(id, numOfDay),
                FreeTimeResponse::new
        );
    }

    //tested
    @Operation(
            summary = "Get free time of teacher by teacherID",
            description = "Get list of free times of the teacher in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of free times of teacher with ID"),
            @ApiResponse(responseCode = "404", description = "Teacher not found")
    })
    @GetMapping(value = "/freetime/teacher/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<FreeTimeResponse> getTeacherFreeTime(
            @PathVariable Long id,
            @RequestParam("numOfDay") @Nullable Integer numOfDay
    ){
        Teacher t = teacherService.getTeacherById(id).orElseThrow(() -> new NotFoundException("Teacher not found"));

        return ObjectResponse.of(
                scheduleActionService.getFreeTimeOfTeacherByDay(id, numOfDay),
                FreeTimeResponse::new
        );
    }
}
