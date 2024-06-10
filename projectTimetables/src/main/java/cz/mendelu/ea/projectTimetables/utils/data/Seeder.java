package cz.mendelu.ea.projectTimetables.utils.data;

import cz.mendelu.ea.projectTimetables.domain.subject.Subject;
import cz.mendelu.ea.projectTimetables.domain.subject.SubjectService;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class Seeder {

    private final SubjectService subjectService;
//    private final ;

    @Autowired
    public Seeder(SubjectService subjectService){
        // constructor
        this.subjectService = subjectService;
    }

    private boolean shouldSeedData() {
        // return
        return subjectService.getAllSubjects().isEmpty();
    }

    @PostConstruct
    public void seedDefaultData() {
        if (!shouldSeedData()) {
            log.info("--- Default data already seeded ---");
            return;
        }

        // else
// todo seed data
        Subject s1 = new Subject(1L, "sub1", "EBC-SUB1");
        subjectService.createSubject(s1);
        Subject s2 = new Subject(2L, "sub2", "EBC-SUB2");
        subjectService.createSubject(s2);
        Subject s3 = new Subject(3L, "sub3", "EBC-SUB3");
        subjectService.createSubject(s3);
        Subject s4 = new Subject(7L, "sub4", "EBC-SUB4");
        subjectService.createSubject(s4);

        log.info("--- Default data seeded ---");
    }

}
