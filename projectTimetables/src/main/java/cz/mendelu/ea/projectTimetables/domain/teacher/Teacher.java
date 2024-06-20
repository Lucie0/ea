package cz.mendelu.ea.projectTimetables.domain.teacher;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.mendelu.ea.projectTimetables.domain.scheduleAction.ScheduleAction;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.validator.constraints.Length;
import org.springframework.lang.NonNull;

import java.util.List;

//Ucitel
//- id          id
//- jmeno       firstName
//- prijmeni    lastName

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Length(min = 3)
    private String firstName;

    @NotNull
    @Length(min = 2)
    private String lastName;

    @OneToMany(mappedBy = "teacher", cascade = CascadeType.REMOVE)
    @JsonIgnore
    private List<ScheduleAction> scheduleActionList;

    public Teacher(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String toString(){
        return "Teacher [" +
                firstName + ", " +
                lastName +
                "]";
    }

}
