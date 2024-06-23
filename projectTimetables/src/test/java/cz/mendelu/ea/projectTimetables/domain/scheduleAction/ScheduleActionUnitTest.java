package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import cz.mendelu.ea.projectTimetables.domain.freeTime.TimeFromTo;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import static org.hamcrest.MatcherAssert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class ScheduleActionUnitTest {

    @Test
    public void testGetAverageDurationOfEvent() {
        List<ScheduleAction> list = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            ScheduleAction sa = new ScheduleAction();
            sa.setTimeFrom(LocalTime.of(8, 0));
            sa.setTimeTo(LocalTime.of(9, 0));
            list.add(sa);
        }

//        System.out.println(list.size());
        ScheduleActionRepository repository = mock(ScheduleActionRepository.class);
        ScheduleActionService service = new ScheduleActionService(repository);

        Duration d = service.getAverageDurationOfEvent(list);
        assertEquals(Duration.ofMinutes(600 / 10L).toHours(), d.toHours());
    }

    @Test
    public void testGetTotalHours() {
        List<ScheduleAction> list = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            ScheduleAction sa = new ScheduleAction();
            sa.setTimeFrom(LocalTime.of(8, 0));
            sa.setTimeTo(LocalTime.of(9, 45));
            list.add(sa);
        }

//        System.out.println(list.size());
        ScheduleActionRepository repository = mock(ScheduleActionRepository.class);
        ScheduleActionService service = new ScheduleActionService(repository);

        Duration d = service.getTotalHours(list);
        assertEquals(Duration.ofMinutes(1050L).toHours(), d.toHours());
        assertEquals(Duration.ofMinutes(1050L).toMinutesPart(), d.toMinutesPart());
    }

    @Test
    public void testGetFreeTimeByTeacher() {
        ScheduleActionRepository repository = mock(ScheduleActionRepository.class);
        ScheduleActionService service = new ScheduleActionService(repository);
        Mockito
                .when(repository.getByTeacherIdAndDayIdOrderByTimeFromAsc(1L, 1))
                .thenReturn(List.of());
        Mockito
                .when(repository.getByTeacherIdAndDayIdOrderByTimeFromAsc(1L, 2))
                .thenReturn(List.of());
        Mockito
                .when(repository.getByTeacherIdAndDayIdOrderByTimeFromAsc(1L, 3))
                .thenReturn(List.of());
        Mockito
                .when(repository.getByTeacherIdAndDayIdOrderByTimeFromAsc(1L, 4))
                .thenReturn(List.of());
        Mockito
                .when(repository.getByTeacherIdAndDayIdOrderByTimeFromAsc(1L, 5))
                .thenReturn(List.of());
        Mockito
                .when(repository.getByTeacherIdAndDayIdOrderByTimeFromAsc(1L, 6))
                .thenReturn(List.of());
        Mockito
                .when(repository.getByTeacherIdAndDayIdOrderByTimeFromAsc(1L, 7))
                .thenReturn(List.of());


        List<TimeFromTo> list = service.getFreeTimeOfTeacherByDay(1L, null);
        assertEquals(List.of(
                new TimeFromTo(LocalTime.of(7, 0), LocalTime.of(19, 0), DayOfWeek.MONDAY),
                new TimeFromTo(LocalTime.of(7, 0), LocalTime.of(19, 0), DayOfWeek.TUESDAY),
                new TimeFromTo(LocalTime.of(7, 0), LocalTime.of(19, 0), DayOfWeek.WEDNESDAY),
                new TimeFromTo(LocalTime.of(7, 0), LocalTime.of(19, 0), DayOfWeek.THURSDAY),
                new TimeFromTo(LocalTime.of(7, 0), LocalTime.of(19, 0), DayOfWeek.FRIDAY),
                new TimeFromTo(LocalTime.of(7, 0), LocalTime.of(19, 0), DayOfWeek.SATURDAY),
                new TimeFromTo(LocalTime.of(7, 0), LocalTime.of(19, 0), DayOfWeek.SUNDAY)
        ), list);
    }

    @Test
    public void testGetFreeTimeByTeacher2() {
        ScheduleActionRepository repository = mock(ScheduleActionRepository.class);
        ScheduleActionService service = new ScheduleActionService(repository);
        ScheduleAction sa1 = new ScheduleAction();
        ScheduleAction sa2 = new ScheduleAction();

        sa1.setTimeFrom(LocalTime.of(8,0));
        sa1.setTimeTo(LocalTime.of(8,45));
        sa1.setDayId(1);
        sa2.setTimeFrom(LocalTime.of(9,0));
        sa2.setTimeTo(LocalTime.of(11,45));
        sa2.setDayId(1);

        Mockito
                .when(repository.getByTeacherIdAndDayIdOrderByTimeFromAsc(1L, 1))
                .thenReturn(List.of(sa1, sa2));

        List<TimeFromTo> list = service.getFreeTimeOfTeacherByDay(1L, 1);
        assertEquals(List.of(
                new TimeFromTo(LocalTime.of(7, 0), LocalTime.of(8, 0), DayOfWeek.MONDAY),
                new TimeFromTo(LocalTime.of(8, 45), LocalTime.of(9, 0), DayOfWeek.MONDAY),
                new TimeFromTo(LocalTime.of(11, 45), LocalTime.of(19, 0), DayOfWeek.MONDAY)
        ), list);
    }

    @Test
    public void testGetWorkloadOfTeacher(){
        ScheduleActionRepository repository = mock(ScheduleActionRepository.class);
        ScheduleActionService service = new ScheduleActionService(repository);
        ScheduleAction sa1 = new ScheduleAction();
        ScheduleAction sa2 = new ScheduleAction();

        sa1.setTimeFrom(LocalTime.of(8,0));
        sa1.setTimeTo(LocalTime.of(8,45));
        sa1.setDayId(1);
        sa2.setTimeFrom(LocalTime.of(9,0));
        sa2.setTimeTo(LocalTime.of(11,45));
        sa2.setDayId(1);

        // list of SA
        Mockito
                .when(repository.getByTeacherId(1L))
                .thenReturn(List.of(sa1, sa2));

        assertEquals(
                DurationFormatUtils.formatDuration(210 * 60 * 1000, "HH:mm:ss", true),
                service.getWorkloadOfTeacher(1L)
        );

    }

}
