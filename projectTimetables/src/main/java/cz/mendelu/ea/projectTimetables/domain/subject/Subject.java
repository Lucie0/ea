package cz.mendelu.ea.projectTimetables.domain.subject;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.Nullable;

//Predmet
//- id      id
//- nazev   name
//- kod     code

@Entity
@Data
@NoArgsConstructor
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Formalni jazyky a prekladace
    @NotNull
    private String name;

    // EBC-FJP
    @NotNull
    private String code;

    public Subject(String name, String code){
        this.name = name;
        this.code = code;
    }
}
