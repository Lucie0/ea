package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import cz.mendelu.ea.projectTimetables.domain.classroom.Classroom;
import cz.mendelu.ea.projectTimetables.domain.freeTime.TimeFromTo;
import cz.mendelu.ea.projectTimetables.utils.exceptions.ClassroomNotAvailableException;
import cz.mendelu.ea.projectTimetables.utils.exceptions.TeacherNotAvailableException;
import jakarta.annotation.Nullable;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class ScheduleActionService {
    // repository
    private final ScheduleActionRepository repository;

    // constructor
    @Autowired
    public ScheduleActionService(ScheduleActionRepository repository) {
        this.repository = repository;
    }

    // functions
    public List<ScheduleAction> getAllScheduleActions() {
        return StreamSupport.stream(repository.findAll().spliterator(), false).collect(Collectors.toList());
    }

    public Optional<ScheduleAction> getById(Long id) {
        return repository.findById(id);
    }

    public ScheduleAction createScheduleAction(ScheduleAction scheduleAction) {

        // ma ucitel volno v danou dobu a dni?
//        System.out.println(scheduleAction.getDayId());
//        System.out.println(repository.findAll());
        List<TimeFromTo> timeFromToListTeacher = getFreeTimeOfTeacherByDay(scheduleAction.getTeacher().getId(), scheduleAction.getDayId());
        if (!isFreeTimeForScheduleAction(timeFromToListTeacher, scheduleAction)){
            throw new TeacherNotAvailableException();
        }

//        System.out.println("Teacher OK");

        // ma ucebna volno v danou dobu a dni?
        List<TimeFromTo> timeFromToListClassroom = getFreeTimeOfClassroomByDay(scheduleAction.getClassroom().getId(), scheduleAction.getDayId());

        if (!isFreeTimeForScheduleAction(timeFromToListClassroom, scheduleAction)){
            throw new ClassroomNotAvailableException();
        }

//        System.out.println("Classroom OK");

        return repository.save(scheduleAction);
    }

    public ScheduleAction updateScheduleAction(Long id, ScheduleAction scheduleAction){
        // ma ucitel volno v danou dobu a dni?
        List<TimeFromTo> timeFromToListTeacher = getFreeTimeOfTeacherByDay(scheduleAction.getTeacher().getId(), scheduleAction.getDayId());
//        System.out.println(timeFromToListTeacher);
        if (!isFreeTimeForScheduleAction(timeFromToListTeacher, scheduleAction)){
            throw new TeacherNotAvailableException();
        }

//        System.out.println("Teacher OK");

        // ma ucebna volno v danou dobu a dni?
        List<TimeFromTo> timeFromToListClassroom = getFreeTimeOfClassroomByDay(scheduleAction.getClassroom().getId(), scheduleAction.getDayId());

        if (!isFreeTimeForScheduleAction(timeFromToListClassroom, scheduleAction)){
            throw new ClassroomNotAvailableException();
        }

        scheduleAction.setId(id);
        return repository.save(scheduleAction);
//        return scheduleAction;
    }

    public void deleteScheduleAction(Long id){
        repository.deleteById(id);
    }

    private boolean isFreeTimeForScheduleAction(List<TimeFromTo> list, ScheduleAction scheduleAction){
        int i = 0;
        // to do predelat do predicate?
        // ulozit si podminky do samotneho vyrazu
        // a pak si to jen volat

//        System.out.println(list);

        // hledej, dokud nenajdes teoreticky spravny interval
        while ((i < list.size())
                && (ChronoUnit.MINUTES.between(list.get(i).getTimeFrom(), scheduleAction.getTimeFrom()) >= 0)
                && (ChronoUnit.MINUTES.between(list.get(i).getTimeTo(), scheduleAction.getTimeTo()) >= 0)
        ) {
            i = i + 1;
        }

//        System.out.println(list.get(i));

        // kontrola, ze oba casy (FROM i TO) jsou UVNITR volneho intervalu
        return i < list.size()
                && (ChronoUnit.MINUTES.between(list.get(i).getTimeFrom(), scheduleAction.getTimeFrom()) >= 0)
                && ChronoUnit.MINUTES.between(list.get(i).getTimeTo(), scheduleAction.getTimeTo()) <= 0;
    }

    public List<ScheduleAction> getScheduleActionByTeacherId(Long teacherId) {
        return repository.getByTeacherId(teacherId);
    }

    public List<ScheduleAction> getScheduleActionByClassroomId(Long classroomId) {
        return repository.getByClassroomId(classroomId);
    }

    public List<ScheduleAction> getScheduleActionBySubjectId(Long subjectId) {
        return repository.getBySubjectId(subjectId);
    }

    //tested
    public String getWorkloadOfTeacher(Long teacherId) {
        long secondsBetween = 0L;
        List<ScheduleAction> list = repository.getByTeacherId(teacherId);

        for (ScheduleAction l : list) {
            secondsBetween = secondsBetween + ChronoUnit.SECONDS.between(l.getTimeFrom(), l.getTimeTo());
        }
        return DurationFormatUtils.formatDuration(secondsBetween * 1000, "HH:mm:ss", true);
    }

    public String getWorkloadOfClassroom(Long classroomId) {
        long secondsBetween = 0L;
        List<ScheduleAction> list = repository.getByClassroomId(classroomId);

        for (ScheduleAction l : list) {
            secondsBetween = secondsBetween + ChronoUnit.SECONDS.between(l.getTimeFrom(), l.getTimeTo());
        }

        return DurationFormatUtils.formatDuration(secondsBetween * 1000, "HH:mm:ss", true);
    }

    public String getWorkloadOfSubject(Long subjectId) {
        long secondsBetween = 0L;
        List<ScheduleAction> list = repository.getBySubjectId(subjectId);

        for (ScheduleAction l : list) {
            secondsBetween = secondsBetween + ChronoUnit.SECONDS.between(l.getTimeFrom(), l.getTimeTo());
        }

        return DurationFormatUtils.formatDuration(secondsBetween * 1000, "HH:mm:ss", true);
    }

    public List<TimeFromTo> getFreeTimeOfClassroomByDay(Long classroomId, @Nullable Integer dayId) {
        List<TimeFromTo> listTimeFromTo = new ArrayList<>();

        if (dayId == null) {
            for (int day = 1; day <= 7; day++) {
                getFreeTimeByIdAndDayId(repository.getByClassroomIdAndDayIdOrderByTimeFromAsc(classroomId, day),listTimeFromTo, day);
            }
        } else {
            getFreeTimeByIdAndDayId(repository.getByClassroomIdAndDayIdOrderByTimeFromAsc(classroomId, dayId),listTimeFromTo, dayId);
        }
        return listTimeFromTo;
    }

    // tested
    public List<TimeFromTo> getFreeTimeOfTeacherByDay(Long teacherId, @Nullable Integer dayId) {
        List<TimeFromTo> listTimeFromTo = new ArrayList<>();

        if (dayId == null) {
            for (int day = 1; day <= 7; day++) {
                getFreeTimeByIdAndDayId(repository.getByTeacherIdAndDayIdOrderByTimeFromAsc(teacherId, day),listTimeFromTo, day);
            }
        } else {
            getFreeTimeByIdAndDayId(repository.getByTeacherIdAndDayIdOrderByTimeFromAsc(teacherId, dayId),listTimeFromTo, dayId);
        }
        return listTimeFromTo;
    }

    // tested
    private void getFreeTimeByIdAndDayId(List<ScheduleAction> list, List<TimeFromTo> listTimeFromTo, Integer dayId) {
        LocalTime start = LocalTime.of(7, 0);
        LocalTime end = LocalTime.of(19, 0);

        for (int i = 0; i < list.size(); i++) {
            if (i == 0 && ChronoUnit.SECONDS.between(start, list.get(0).getTimeFrom()) > 0) {
                listTimeFromTo.add(new TimeFromTo(start, list.get(0).getTimeFrom(), DayOfWeek.of(dayId)));
            } else if (ChronoUnit.SECONDS.between(list.get(i - 1).getTimeTo(), list.get(i).getTimeFrom()) > 0) {
                listTimeFromTo.add(new TimeFromTo(list.get(i - 1).getTimeTo(), list.get(i).getTimeFrom(), DayOfWeek.of(dayId)));
            }
        }
        if (!list.isEmpty() && (ChronoUnit.SECONDS.between(list.get(list.size() - 1).getTimeTo(), end) > 0)) {
            listTimeFromTo.add(new TimeFromTo(list.get(list.size() - 1).getTimeTo(), end, DayOfWeek.of(dayId)));
        } else {
            listTimeFromTo.add(new TimeFromTo(start, end, DayOfWeek.of(dayId)));
        }
    }

    //tested
    public Duration getAverageDurationOfEvent(List<ScheduleAction> scheduleActionList){
        if (scheduleActionList.isEmpty()){
            return Duration.ZERO;
        }
        return Duration.ofMinutes(getTotalHours(scheduleActionList).toMinutes()/scheduleActionList.size());
    }

    //tested
    public Duration getTotalHours(List<ScheduleAction> scheduleActionList){
        Duration d = Duration.ZERO;
        for (ScheduleAction sa : scheduleActionList){
            d = d.plusMinutes(ChronoUnit.MINUTES.between(sa.getTimeFrom(),sa.getTimeTo()));
        }

        return Duration.ofMinutes(d.toMinutes());
    }

}
