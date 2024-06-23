package cz.mendelu.ea.projectTimetables.domain.classroom;

import cz.mendelu.ea.projectTimetables.domain.purpose.PurposeService;
import cz.mendelu.ea.projectTimetables.domain.type.TypeService;
import cz.mendelu.ea.projectTimetables.utils.exceptions.NotFoundException;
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
    private Long typeId;

    // poslucharna
    @NotNull
    private Long purposeId;

    // 400
    @NotNull
    @Min(0)
    private int capacity;

    public void toClassroom(Classroom classroom, TypeService typeService, PurposeService purposeService) {
        classroom.setCapacity(this.capacity);
        classroom.setType(typeService.getById(this.typeId).orElseThrow(() -> new NotFoundException("Type not found")));
        classroom.setPurpose(purposeService.getById(this.purposeId).orElseThrow(() -> new NotFoundException("Purpose not found")));
        classroom.setSpecification(this.specification);
    }

    public ClassroomRequest(String specification, Long typeId, Long purposeId, int capacity){
        this.specification = specification;
        this.typeId = typeId;
        this.purposeId = purposeId;
        this.capacity = capacity;
    }
}
