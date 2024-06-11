package cz.mendelu.ea.projectTimetables.domain.subject;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@AllArgsConstructor
@Data
public class SubjectRequest {
    // Formalni jazyky a prekladace
    @NotNull
    private String name;

    // EBC-FJP
    @NotNull
    private String code;

    // to Subject
    public void toSubject(Subject subject, SubjectService subjectService){
        subject.setId(-1L);
        subject.setName(this.name);
        subject.setCode(this.code);
        // todo jeste neco potreba?
    }
}
