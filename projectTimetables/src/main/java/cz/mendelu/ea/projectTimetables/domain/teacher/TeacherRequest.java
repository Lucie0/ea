package cz.mendelu.ea.projectTimetables.domain.teacher;

import cz.mendelu.ea.projectTimetables.domain.subject.Subject;
import cz.mendelu.ea.projectTimetables.domain.subject.SubjectService;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
    public void toTeacher(Teacher teacher, TeacherService teacherService){
        teacher.setFirstName(this.firstName);
        teacher.setLastName(this.lastName);
        // todo jeste neco potreba?
    }

    public TeacherRequest(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }
}

