package cz.mendelu.ea.projectTimetables.domain.type;

import cz.mendelu.ea.projectTimetables.domain.teacher.Teacher;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class TypeResponse {

    @NotNull
    private Long id;

    @NotNull
    private String name;

    public TypeResponse(Type type){
        this.id = type.getId();
        this.name = type.getName();
    }
}
