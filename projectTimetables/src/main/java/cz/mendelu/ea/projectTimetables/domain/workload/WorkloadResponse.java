package cz.mendelu.ea.projectTimetables.domain.workload;

import lombok.Data;
import org.apache.commons.lang3.time.DurationFormatUtils;

import java.time.Duration;
import java.time.LocalTime;

@Data
public class WorkloadResponse {

//    private Duration workload;
    private String workload;

    // to do swagger, lze nejak definovat, ze je to string v danem formatu?
    public WorkloadResponse(String workload){
        this.workload = workload;
    }

//    public String toString(){
//        return DurationFormatUtils.formatDuration(workload.toMillis(), "HH:mm:ss", true);
//    }
}
