package cz.mendelu.ea.projectTimetables.domain.teacher;

import cz.mendelu.ea.projectTimetables.domain.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class TeacherService {
    // repository
    private final TeacherRepository repository;

    // constructor
    @Autowired
    public TeacherService(TeacherRepository repository){
        this.repository = repository;
    }

    // functions
    public List<Teacher> getAllTeachers(){
        return StreamSupport.stream(repository.findAll().spliterator(), false).collect(Collectors.toList());
    }

    public Optional<Teacher> getTeacherById(Long id){
        return repository.findById(id);
    }

    public Teacher createTeacher(Teacher teacher){
        return repository.save(teacher);
    }

    public Teacher updateTeacher(Long id, Teacher teacher){
        teacher.setId(id);
        return repository.save(teacher);
    }

    public void deleteTeacher(Long id){
        repository.deleteById(id);
    }


}
