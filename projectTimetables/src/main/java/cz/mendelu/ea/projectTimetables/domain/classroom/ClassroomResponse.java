package cz.mendelu.ea.projectTimetables.domain.classroom;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class ClassroomResponse {

    @NotNull
    private Long id;

    // Q01
    @NotNull
    @Length(min = 3)
    private String specification;

    // poslucharna velka
    @NotNull
    private String type;

    // poslucharna
    @NotNull
    private String purpose;

    // 400
    @NotNull
    @Min(0)
    private int capacity;

    public ClassroomResponse(Classroom classroom){
        this.id = classroom.getId();
        this.specification = classroom.getSpecification();
        this.purpose = classroom.getPurpose();
        this.type = classroom.getType();
        this.capacity = classroom.getCapacity();
    }
}
