package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.mendelu.ea.projectTimetables.domain.classroom.ClassroomService;
import cz.mendelu.ea.projectTimetables.domain.subject.SubjectService;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherService;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@NoArgsConstructor
public class ScheduleActionRequest {

    private Long teacher_id;

    private Long subject_id;

    private Long classroom_id;

//    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime timeFrom;

//    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime timeTo;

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
        scheduleAction.setDayId(DayOfWeek.of(this.numberOfDayOfWeek));
    }


}
