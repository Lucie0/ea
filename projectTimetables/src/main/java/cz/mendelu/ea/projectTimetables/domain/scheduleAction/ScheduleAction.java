package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.mendelu.ea.projectTimetables.domain.classroom.Classroom;
import cz.mendelu.ea.projectTimetables.domain.subject.Subject;
import cz.mendelu.ea.projectTimetables.domain.teacher.Teacher;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

// rozvrhova akce
// teacher id
// subject id
// classroom id
// time from
// time to


@Entity
@Data
@NoArgsConstructor
public class ScheduleAction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne
    private Teacher teacher;

//    @NotNull
    @ManyToOne
    private Subject subject;

    @NotNull
    @ManyToOne
    private Classroom classroom;

//    @NotNull
//    @JsonFormat(pattern = "H:mm:ss")
    private LocalTime timeFrom;

//    @NotNull
//    @JsonFormat(pattern = "hh:mm:ss")
    private LocalTime timeTo;

    private int dayId;

    public ScheduleAction(Teacher teacher, Subject subject, Classroom classroom, LocalTime timeFrom, LocalTime timeTo,
                          int numberOfDayOfWeek){
        this.teacher = teacher;
        this.subject = subject;
        this.classroom = classroom;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
        this.dayId = numberOfDayOfWeek;
    }

}
