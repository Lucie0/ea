package cz.mendelu.ea.projectTimetables.domain.classroom;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;


// todo: je to OKAY? Mit id i popisek?

@Data
public class ClassroomResponse {

    private Long id;

    // Q01
    private String specification;

    // poslucharna velka
    private Long typeId;

    private String type = "";

    // poslucharna
    private Long purposeId;

    private String purpose = "";

    // 400
    @NotNull
    @Min(0)
    private int capacity;

    public ClassroomResponse(Classroom classroom){
        this.id = classroom.getId();
        this.specification = classroom.getSpecification();
        this.purposeId = classroom.getPurpose().getId();
        this.purpose = classroom.getPurpose().getName();
        if (classroom.getType() != null) {
            this.typeId = classroom.getType().getId();
            this.type = classroom.getType().getName();
        }
        this.capacity = classroom.getCapacity();
    }
}
