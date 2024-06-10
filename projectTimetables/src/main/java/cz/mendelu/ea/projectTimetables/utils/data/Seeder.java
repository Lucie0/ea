package cz.mendelu.ea.projectTimetables.utils.data;

import cz.mendelu.ea.projectTimetables.domain.classroom.Classroom;
import cz.mendelu.ea.projectTimetables.domain.classroom.ClassroomService;
import cz.mendelu.ea.projectTimetables.domain.subject.Subject;
import cz.mendelu.ea.projectTimetables.domain.subject.SubjectService;
import cz.mendelu.ea.projectTimetables.domain.teacher.Teacher;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherService;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class Seeder {

    private final SubjectService subjectService;
    private final TeacherService teacherService;
    private final ClassroomService classroomService;

    @Autowired
    public Seeder(SubjectService subjectService, TeacherService teacherService, ClassroomService classroomService){
        // constructor
        this.subjectService = subjectService;
        this.teacherService = teacherService;
        this.classroomService = classroomService;
    }

    private boolean shouldSeedData() {
        // return
        return subjectService.getAllSubjects().isEmpty() || teacherService.getAllTeachers().isEmpty();
    }

    @PostConstruct
    public void seedDefaultData() {
        if (!shouldSeedData()) {
            log.info("--- Default data already seeded ---");
            return;
        }

        // else
        Subject s1 = new Subject(1L, "sub1", "EBC-SUB1");
        subjectService.createSubject(s1);
        Subject s2 = new Subject(2L, "sub2", "EBC-SUB2");
        subjectService.createSubject(s2);
        Subject s3 = new Subject(3L, "sub3", "EBC-SUB3");
        subjectService.createSubject(s3);
        Subject s4 = new Subject(7L, "sub4", "EBC-SUB4");
        subjectService.createSubject(s4);

        Teacher t1 = new Teacher(1L, "Abb", "bbb");
        teacherService.createTeacher(t1);
        Teacher t2 = new Teacher(3L, "BBB", "bbb");
        teacherService.createTeacher(t2);
        Teacher t3 = new Teacher(6L, "ccc", "bbb");
        teacherService.createTeacher(t3);
        Teacher t4 = new Teacher(7L, "ddd", "DDd");
        teacherService.createTeacher(t4);

        Classroom c1 = new Classroom(1L, "Q01", "poslucharna", "velka poslucharna", 400);
        classroomService.createClassroom(c1);

        log.info("--- Default data seeded ---");
    }

}
