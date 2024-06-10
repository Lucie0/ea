package cz.mendelu.ea.projectTimetables.domain.teacher;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class TeacherResponse {

    @NotNull
    private Long id;

    @NotNull
    @Length(min = 3)
    private String firstName;

    @NotNull
    @Length(min = 2)
    private String lastName;

    // constructor
    public TeacherResponse(Teacher teacher){
        this.id = teacher.getId();
        this.firstName = teacher.getFirstName();
        this.lastName = teacher.getLastName();
    }
}
