package cz.mendelu.ea.projectTimetables.domain.purpose;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PurposeResponse {

    @NotNull
    private Long id;

    @NotNull
    private String name;

    public PurposeResponse(Purpose purpose){
        this.id = purpose.getId();
        this.name = purpose.getName();
    }
}
