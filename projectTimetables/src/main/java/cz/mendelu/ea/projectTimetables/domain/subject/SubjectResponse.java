package cz.mendelu.ea.projectTimetables.domain.subject;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubjectResponse {
    private Long id;

    // Formalni jazyky a prekladace
    private String name;

    // EBC-FJP
    private String code;

    // constructor
    public SubjectResponse(Subject subject){
        this.id = subject.getId();
        this.name = subject.getName();
        this.code = subject.getCode();
    }

}
