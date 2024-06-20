package cz.mendelu.ea.projectTimetables.domain.subject;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.mendelu.ea.projectTimetables.domain.scheduleAction.ScheduleAction;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.lang.Nullable;

import java.util.List;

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

    @OneToMany(mappedBy = "subject", cascade = CascadeType.REMOVE)
    @JsonIgnore
    private List<ScheduleAction> scheduleActionList;

    public Subject(String name, String code){
        this.name = name;
        this.code = code;
    }

    public String toString(){
        return "Subject ["+
                name +", " +
                code +
                "]";
    }
}
