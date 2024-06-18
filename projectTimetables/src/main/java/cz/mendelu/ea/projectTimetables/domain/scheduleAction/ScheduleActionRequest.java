package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.mendelu.ea.projectTimetables.domain.classroom.ClassroomService;
import cz.mendelu.ea.projectTimetables.domain.subject.SubjectService;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherService;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.time.LocalTime;

// rozvrhova akce
// teacher id
// subject id
// classroom id
// time from
// time to


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScheduleActionRequest {

    @NotNull
    private Long teacher_id;

    @NotNull
    private Long subject_id;

    @NotNull
    private Long classroom_id;

    @NotNull
    private LocalTime timeFrom;

    @NotNull
    private LocalTime timeTo;

    @NotNull
    @Min(1)
    @Max(7)
    private int numberOfDayOfWeek;

    public void toScheduleAction(ScheduleAction scheduleAction, ClassroomService classroomService,
                                 SubjectService subjectService, TeacherService teacherService){
        scheduleAction.setSubject(subjectService.getSubjectById(this.subject_id).orElse(null));
        scheduleAction.setClassroom(classroomService.getClassroomById(this.classroom_id).orElse(null));
        scheduleAction.setTeacher(teacherService.getTeacherById(this.teacher_id).orElse(null));

        System.out.println(this.getTimeTo());
        System.out.println(this.getTimeFrom().getClass());

        scheduleAction.setTimeFrom(this.getTimeFrom());
        scheduleAction.setTimeTo(this.getTimeTo());
        scheduleAction.setDayId(numberOfDayOfWeek);
    }
}
