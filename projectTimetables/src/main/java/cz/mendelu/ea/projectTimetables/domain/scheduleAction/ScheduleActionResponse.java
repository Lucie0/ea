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

    private Long id;

    private Long teacherId;

    private Long subjectId;

    private Long classroomId;

    private LocalTime timeFrom;
    private LocalTime timeTo;

    private DayOfWeek dayOfWeek;

    public ScheduleActionResponse(ScheduleAction scheduleAction){
        this.id = scheduleAction.getId();
        this.teacherId = scheduleAction.getTeacher().getId();
        this.classroomId = scheduleAction.getClassroom().getId();
        this.subjectId = scheduleAction.getSubject().getId();
        this.timeFrom = scheduleAction.getTimeFrom();
        this.timeTo = scheduleAction.getTimeTo();
        this.dayOfWeek = DayOfWeek.of(scheduleAction.getDayId());
    }


}
