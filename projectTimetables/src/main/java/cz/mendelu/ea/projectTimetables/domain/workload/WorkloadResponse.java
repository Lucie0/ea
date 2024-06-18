package cz.mendelu.ea.projectTimetables.domain.workload;

import lombok.Data;

import java.time.LocalTime;

@Data
public class WorkloadResponse {

    private LocalTime workload;

    public WorkloadResponse(LocalTime workload){
        this.workload = workload;
    }
}
