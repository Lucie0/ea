package cz.mendelu.ea.projectTimetables.domain.teacher;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class TeacherRequest {
    @NotNull
    @Length(min = 3)
    private String firstName;

    @NotNull
    @Length(min = 2)
    private String lastName;

    // to Teacher
    public void toTeacher(Teacher teacher){
        teacher.setFirstName(this.firstName);
        teacher.setLastName(this.lastName);
    }

    public TeacherRequest(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }
}

