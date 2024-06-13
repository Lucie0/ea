package cz.mendelu.ea.projectTimetables.utils.data;

import cz.mendelu.ea.projectTimetables.domain.classroom.Classroom;
import cz.mendelu.ea.projectTimetables.domain.classroom.ClassroomService;
import cz.mendelu.ea.projectTimetables.domain.purpose.Purpose;
import cz.mendelu.ea.projectTimetables.domain.purpose.PurposeService;
import cz.mendelu.ea.projectTimetables.domain.subject.Subject;
import cz.mendelu.ea.projectTimetables.domain.subject.SubjectService;
import cz.mendelu.ea.projectTimetables.domain.teacher.Teacher;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherService;
import cz.mendelu.ea.projectTimetables.domain.type.Type;
import cz.mendelu.ea.projectTimetables.domain.type.TypeService;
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
    private final TypeService typeService;
    private final PurposeService purposeService;

    @Autowired
    public Seeder(SubjectService subjectService, TeacherService teacherService, ClassroomService classroomService, TypeService typeService, PurposeService purposeService){
        // constructor
        this.subjectService = subjectService;
        this.teacherService = teacherService;
        this.classroomService = classroomService;
        this.typeService = typeService;
        this.purposeService = purposeService;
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
        Subject s1 = new Subject("sub1", "EBC-SUB1");
        subjectService.createSubject(s1);
        Subject s2 = new Subject("sub2", "EBC-SUB2");
        subjectService.createSubject(s2);
        Subject s3 = new Subject("sub3", "EBC-SUB3");
        subjectService.createSubject(s3);
        Subject s4 = new Subject("sub4", "EBC-SUB4");
        subjectService.createSubject(s4);

        Teacher t1 = Teacher.builder().firstName("Aaa").lastName("Aaaa").build();
        teacherService.createTeacher(t1);
        Teacher t2 = new Teacher("BBB", "bbb");
        teacherService.createTeacher(t2);
        Teacher t3 = new Teacher("ccc", "bbb");
        teacherService.createTeacher(t3);
        Teacher t4 = new Teacher("ddd", "DDd");
        teacherService.createTeacher(t4);

        Classroom c1 = new Classroom("Q01", "poslucharna", "velka poslucharna", 400);
        classroomService.createClassroom(c1);

        Type type1 = new Type("Posluchárna velká");
        typeService.createType(type1);
        Type type2 = new Type("Učebna počítačová");
        typeService.createType(type2);
        Type type3 = new Type("Laboratoř");
        typeService.createType(type3);
        Type type4 = new Type("Učebna, cvičebna, malá posluchárna");
        typeService.createType(type4);
        Type type5 = new Type("Učebna specializovaná");
        typeService.createType(type5);
        Type type6 = new Type("Zasedací a společenská místnost");
        typeService.createType(type6);

        Purpose p1 = new Purpose("101 - Posluchárna");
        purposeService.createPurpose(p1);
        Purpose p2 = new Purpose("102 - Cvičebna");
        purposeService.createPurpose(p2);
        Purpose p3 = new Purpose("103 - Laboratoř");
        purposeService.createPurpose(p3);
        Purpose p4 = new Purpose("110 - Zasedací místnost pedagogů");
        purposeService.createPurpose(p4);
        Purpose p5 = new Purpose("116 - Zasedací místnost zaměstnanců");
        purposeService.createPurpose(p5);
        Purpose p6 = new Purpose("134 - Knihovna");
        purposeService.createPurpose(p6);

        log.info("--- Default data seeded ---");
    }

}
