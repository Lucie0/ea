package cz.mendelu.ea.projectTimetables.domain.classroom;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.mendelu.ea.projectTimetables.domain.purpose.Purpose;
import cz.mendelu.ea.projectTimetables.domain.scheduleAction.ScheduleAction;
import cz.mendelu.ea.projectTimetables.domain.type.Type;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.util.List;

//Ucebna
//- id                  id
//- oznaceni (nazev)    specification
//- druh                type
//- ucel                purpose
//- kapacita            capacity

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Classroom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Q01
    @NotNull
    @Length(min = 3)
    private String specification;

    // poslucharna velka
    @ManyToOne
    private Type type;

    // poslucharna
    @NotNull
    @ManyToOne
    private Purpose purpose;

    // 400
    @NotNull
    @Min(0)
    private int capacity;

    @OneToMany(mappedBy = "classroom")
    @JsonIgnore
    private List<ScheduleAction> scheduleActionList;

//    @OneToMany(mappedBy = "fearHouse")
//    List<Ghost> ghosts;

//    public FearHouse(Long id, String name){
//        this.id = id;
//        this.name = name;
//    }

    public Classroom(String specification, int capacity, Type type, Purpose purpose){
        this.specification = specification;
        this.type = type;
        this.purpose = purpose;
        this.capacity = capacity;
    }
    public String toString(){
        return "Classroom ["+
                specification +", " +
                type + "," +
                purpose + ", " +
                capacity +
                "]";
    }

}
