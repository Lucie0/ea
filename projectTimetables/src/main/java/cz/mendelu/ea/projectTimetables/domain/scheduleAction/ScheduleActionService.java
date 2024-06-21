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
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
        List<ScheduleAction> list = new ArrayList<>();
        repository.findAll().forEach(list::add);

        return list;
    }

    public Optional<ScheduleAction> getById(Long id) {
        return repository.findById(id);
    }

    public ScheduleAction createScheduleAction(ScheduleAction scheduleAction) {

        // ma ucitel volno v danou dobu a dni?
        System.out.println(scheduleAction.getDayId());
        System.out.println(repository.findAll());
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
        System.out.println(timeFromToListTeacher);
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
        // todo predelat do predicate?
        // ulozit si podminky do samotneho vyrazu
        // a pak si to jen volat

        System.out.println(list);

        // hledej, dokud nenajdes teoreticky spravny interval
        while ((i < list.size())
                && (ChronoUnit.MINUTES.between(list.get(i).getTimeFrom(), scheduleAction.getTimeFrom()) >= 0)
                && (ChronoUnit.MINUTES.between(list.get(i).getTimeTo(), scheduleAction.getTimeTo()) >= 0)
        ) {
            i = i + 1;
        }

        System.out.println(list.get(i));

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

    public String getWorkloadOfTeacher(Long teacherId) {
//        System.out.println(repository.getWorkloadOfTeacher(teacherId));
//        ScheduleAction s = repository.getScheduleActionById(1L);
//        Duration d = Duration.ofSeconds(1000);
//        System.out.println(DurationFormatUtils.formatDuration(1000*1000, "HH:mm:ss", true));

        long secondsBetween = 0L;
        List<ScheduleAction> list = repository.getByTeacherId(teacherId);
//        list.forEach(l -> System.out.println(l.getTimeFrom() + "," + l.getTimeTo()));

//        LocalTime workload = LocalTime.of(0,0);
//        List<LocalTime> d = new ArrayList<>();

        for (ScheduleAction l : list) {
            secondsBetween = secondsBetween + ChronoUnit.SECONDS.between(l.getTimeFrom(), l.getTimeTo());

//            d.add(l.getTimeTo().minusMinutes(l.getTimeFrom().getMinute()).minusHours(l.getTimeFrom().getHour()));
        }

//        long hours = secondsBetween / 60;


//        Duration workload = Duration.ZERO;
//        System.out.println(d);
//        System.out.println(workload);
//
//        for (LocalTime localTime : d) {
//            workload = workload.plusHours(localTime.getHour());
//            workload = workload.plusMinutes(localTime.getMinute());
//        }

//        System.out.println(sum);
//        System.out.println(sum.toHours() + ":" + sum.toMinutesPart() + ":" + sum.toSecondsPart());
//        return LocalTime.of((int) workload.toHours(), workload.toMinutesPart(), workload.toSecondsPart());
        return DurationFormatUtils.formatDuration(secondsBetween * 1000, "HH:mm:ss", true);

//        return workload;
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

}
