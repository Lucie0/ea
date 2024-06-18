package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import org.hibernate.annotations.processing.SQL;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;

public interface ScheduleActionRepository extends CrudRepository<ScheduleAction, Long> {
    public List<ScheduleAction> getScheduleActionByTeacher_IdOrderByTimeFrom(Long teacherId);
    public List<ScheduleAction> getScheduleActionByClassroom_IdOrderByTimeFrom(Long classroomId);
    public List<ScheduleAction> getScheduleActionBySubject_IdOrderByTimeFrom(Long subjectId);

//    @Query("""
//            select sum(sub.t) from
//                   (select (s.timeTo - s.timeFrom) as t from ScheduleAction s
//                    where s.teacher.id = 1) as sub
//        """)
//    public BigDecimal getWorkloadOfTeacher(Long teacherId);

}
