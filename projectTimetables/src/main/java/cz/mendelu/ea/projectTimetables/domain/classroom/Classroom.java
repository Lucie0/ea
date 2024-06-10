package cz.mendelu.ea.projectTimetables.domain.classroom;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.Min;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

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
    @NotNull
    private Long id;

    // Q01
    @NotNull
    @Length(min = 3)
    private String specification;

    // poslucharna velka
    @NotNull
    private String type;

    // poslucharna
    @NotNull
    private String purpose;

    // 400
    @NotNull
    @Min(0)
    private int capacity;

//    @OneToMany(mappedBy = "fearHouse")
//    List<Ghost> ghosts;

//    public FearHouse(Long id, String name){
//        this.id = id;
//        this.name = name;
//    }

    // todo constructor

}
