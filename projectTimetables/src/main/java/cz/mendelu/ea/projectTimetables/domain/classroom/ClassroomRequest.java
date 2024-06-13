package cz.mendelu.ea.projectTimetables.domain.classroom;

import cz.mendelu.ea.projectTimetables.domain.purpose.Purpose;
import cz.mendelu.ea.projectTimetables.domain.type.Type;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ClassroomRequest {
    // Q01
    @NotNull
    private String specification;

    // poslucharna velka
    @NotNull
    private Type type;

    // poslucharna
    @NotNull
    private Purpose purpose;

    // 400
    @NotNull
    @Min(0)
    private int capacity;

    public void toClassroom(Classroom classroom, ClassroomService classroomService) {
        classroom.setCapacity(this.capacity);
        classroom.setType(this.type);
        classroom.setPurpose(this.purpose);
        classroom.setSpecification(this.specification);
    }
}
