package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import org.hibernate.annotations.processing.SQL;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;

public interface ScheduleActionRepository extends CrudRepository<ScheduleAction, Long> {
    List<ScheduleAction> getByTeacherId(Long teacherId);
    List<ScheduleAction> getByClassroomId(Long classroomId);
    List<ScheduleAction> getByClassroomIdAndDayIdOrderByTimeFromAsc(Long classroomId, int dayId);
    List<ScheduleAction> getByTeacherIdAndDayIdOrderByTimeFromAsc(Long teacherId, int dayId);
    List<ScheduleAction> getBySubjectId(Long subjectId);

//    List<ScheduleAction> getAllBy
}
