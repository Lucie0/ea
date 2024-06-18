package cz.mendelu.ea.projectTimetables.domain.freeTime;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalTime;

@AllArgsConstructor
@Data
public class TimeFromTo {
    private LocalTime timeFrom;
    private LocalTime timeTo;
}
