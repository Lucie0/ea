package cz.mendelu.ea.projectTimetables.domain.purpose;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.mendelu.ea.projectTimetables.domain.classroom.Classroom;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Purpose {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String name;

    @OneToMany(mappedBy = "purpose")
    @JsonIgnore
    private List<Classroom> classroomList;

    public Purpose(String name){
        this.name = name;
    }

    public String toString(){
        return "Purpose [" + name + "]";
    }

}
