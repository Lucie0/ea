//package cz.mendelu.ea.projectTimetables.domain.classroom;
//
//import cz.mendelu.ea.projectTimetables.domain.purpose.PurposeService;
//import cz.mendelu.ea.projectTimetables.domain.type.TypeService;
//import jakarta.validation.constraints.Min;
//import jakarta.validation.constraints.NotNull;
//import lombok.Data;
//
//@Data
//public class ClassroomRequest {
//    // Q01
//    @NotNull
//    private String specification;
//
//    // poslucharna velka
//    @NotNull
//    private Long type_id;
//
//    // poslucharna
//    @NotNull
//    private Long purpose_id;
//
//    // 400
//    @NotNull
//    @Min(0)
//    private int capacity;
//
//    public void toClassroom(Classroom classroom, TypeService typeService, PurposeService purposeService) {
//        classroom.setCapacity(this.capacity);
//        classroom.setType(typeService.getById(this.type_id).orElse(null));
//        classroom.setPurpose(purposeService.getById(this.purpose_id).orElse(null));
//        classroom.setSpecification(this.specification);
//    }
//
//    public ClassroomRequest(String specification, Long type_id, Long purpose_id, int capacity){
//        this.specification = specification;
//        this.type_id = type_id;
//        this.purpose_id = purpose_id;
//        this.capacity = capacity;
//    }
//}
