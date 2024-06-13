package cz.mendelu.ea.projectTimetables.domain.classroom;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;


// todo: je to OKAY? Mit id i popisek?

@Data
public class ClassroomResponse {

    @NotNull
    private Long id;

    // Q01
    @NotNull
    @Length(min = 3)
    private String specification;

    // poslucharna velka
    private Long type_id;

    private String type = "";

    // poslucharna
    @NotNull
    private Long purpose_id;

    private String purpose = "";

    // 400
    @NotNull
    @Min(0)
    private int capacity;

    public ClassroomResponse(Classroom classroom){
        this.id = classroom.getId();
        this.specification = classroom.getSpecification();
        this.purpose_id = classroom.getPurpose().getId();
        this.purpose = classroom.getPurpose().getName();
        if (classroom.getType() != null) {
            this.type_id = classroom.getType().getId();
            this.type = classroom.getType().getName();
        } else {
//            this.type_id = null;
//            this.type = "null";
        }
        this.capacity = classroom.getCapacity();
    }
}
