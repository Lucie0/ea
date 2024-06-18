package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import cz.mendelu.ea.projectTimetables.domain.classroom.Classroom;
import cz.mendelu.ea.projectTimetables.domain.subject.Subject;
import cz.mendelu.ea.projectTimetables.domain.teacher.Teacher;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

// rozvrhova akce
// teacher id
// subject id
// classroom id
// time from
// time to


@Data
@NoArgsConstructor
public class ScheduleActionResponse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long teacher_id;

    private Long subject_id;

    private Long classroom_id;

    private LocalTime timeFrom;
    private LocalTime timeTo;

    private DayOfWeek dayOfWeek;

    public ScheduleActionResponse(ScheduleAction scheduleAction){
        this.id = scheduleAction.getId();
        this.teacher_id = scheduleAction.getTeacher().getId();
        this.classroom_id = scheduleAction.getClassroom().getId();
        this.subject_id = scheduleAction.getSubject().getId();
        this.timeFrom = scheduleAction.getTimeFrom();
        this.timeTo = scheduleAction.getTimeTo();
        this.dayOfWeek = DayOfWeek.of(scheduleAction.getDayId());
    }


}
