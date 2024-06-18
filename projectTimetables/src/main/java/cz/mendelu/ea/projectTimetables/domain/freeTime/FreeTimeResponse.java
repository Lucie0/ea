package cz.mendelu.ea.projectTimetables.domain.freeTime;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@AllArgsConstructor
@Data
public class FreeTimeResponse {
    private List<TimeFromTo> listOfFreeTimes;
}
