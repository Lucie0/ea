package cz.mendelu.ea.projectTimetables.domain.teacher;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.validator.constraints.Length;
import org.springframework.lang.NonNull;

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

    public Teacher(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }
}
