package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import cz.mendelu.ea.projectTimetables.domain.freeTime.FreeTimeResponse;
import cz.mendelu.ea.projectTimetables.domain.freeTime.TimeFromTo;
import cz.mendelu.ea.projectTimetables.domain.purpose.Purpose;
import cz.mendelu.ea.projectTimetables.domain.purpose.PurposeRepository;
import cz.mendelu.ea.projectTimetables.utils.exceptions.NotFoundException;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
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
    public ScheduleActionService(ScheduleActionRepository repository){
        this.repository = repository;
    }

    // functions
    public List<ScheduleAction> getAllScheduleActions(){
        List<ScheduleAction> list = new ArrayList<>();
        repository.findAll().forEach(list::add);

        return list;
    }

    public Optional<ScheduleAction> getById(Long id){
        return repository.findById(id);
    }

    public ScheduleAction createScheduleAction(ScheduleAction scheduleAction){
        System.out.println(scheduleAction);
        return repository.save(scheduleAction);
    }

    public List<ScheduleAction> getScheduleActionByTeacherId(Long teacherId){
        return repository.getScheduleActionByTeacher_IdOrderByTimeFrom(teacherId);
    }

    public String getWorkloadOfTeacher(Long teacherId){
//        System.out.println(repository.getWorkloadOfTeacher(teacherId));
//        ScheduleAction s = repository.getScheduleActionById(1L);
//        Duration d = Duration.ofSeconds(1000);
//        System.out.println(DurationFormatUtils.formatDuration(1000*1000, "HH:mm:ss", true));

        long secondsBetween = 0L;
        List<ScheduleAction> list = repository.getScheduleActionByTeacher_IdOrderByTimeFrom(teacherId);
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

    public String getWorkloadOfClassroom(Long classroomId){
        long secondsBetween = 0L;
        List<ScheduleAction> list = repository.getScheduleActionByClassroom_IdOrderByTimeFrom(classroomId);

        for (ScheduleAction l : list) {
            secondsBetween = secondsBetween + ChronoUnit.SECONDS.between(l.getTimeFrom(), l.getTimeTo());
        }

        return DurationFormatUtils.formatDuration(secondsBetween * 1000, "HH:mm:ss", true);
    }

    public String getWorkloadOfSubject(Long subjectId){
        long secondsBetween = 0L;
        List<ScheduleAction> list = repository.getScheduleActionBySubject_IdOrderByTimeFrom(subjectId);

        for (ScheduleAction l : list) {
            secondsBetween = secondsBetween + ChronoUnit.SECONDS.between(l.getTimeFrom(), l.getTimeTo());
        }

        return DurationFormatUtils.formatDuration(secondsBetween * 1000, "HH:mm:ss", true);
    }

    public List<TimeFromTo> getFreeTimeOfClassroom(Long classroomId){
        List<ScheduleAction> list = repository.getScheduleActionByClassroom_IdOrderByTimeFrom(classroomId);
        LocalTime start = LocalTime.of(7,0);
        LocalTime end = LocalTime.of(19,0);
        List<TimeFromTo> listTimeFromTo = new ArrayList<>();

        for (int i = 0; i < list.size(); i++){
            if (i == 0){
                listTimeFromTo.add(new TimeFromTo(start, list.get(0).getTimeFrom()));
            } else {
                listTimeFromTo.add(new TimeFromTo(list.get(i-1).getTimeTo(), list.get(i).getTimeFrom()));
            }
        }
        listTimeFromTo.add(new TimeFromTo(list.get(list.size()-1).getTimeTo(),end));


//        System.out.println(new FreeTimeResponse(
//                List.of(new TimeFromTo(start,LocalTime.of(8,0)),
//                        new TimeFromTo(LocalTime.of(8,45), LocalTime.of(9,0)),
//                        new TimeFromTo(LocalTime.of(10,45), end)
//                )));
        //
        System.out.println(listTimeFromTo);

        return listTimeFromTo;
    }

}
