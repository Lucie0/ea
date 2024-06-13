package cz.mendelu.ea.projectTimetables.domain.type;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.mendelu.ea.projectTimetables.domain.classroom.Classroom;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Type {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String name;

    @OneToMany(mappedBy = "type")
    @JsonIgnore
    private List<Classroom> classroomList;

    public Type(String name){
        this.name = name;
    }

    public String toString(){
        return "Type [" + name + "]";
    }

}
