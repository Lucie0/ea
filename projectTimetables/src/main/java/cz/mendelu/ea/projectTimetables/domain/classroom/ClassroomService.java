package cz.mendelu.ea.projectTimetables.domain.classroom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class ClassroomService {
    // repository
    private final ClassroomRepository repository;
    // constructor

    @Autowired
    public ClassroomService(ClassroomRepository classroomRepository) {
        this.repository = classroomRepository;
    }

    // fuctions
    public List<Classroom> getAllClassrooms(){
        return StreamSupport.stream(repository.findAll().spliterator(), false).collect(Collectors.toList());
    }

    public Optional<Classroom> getClassroomById(Long id) {
        return repository.findById(id);
    }

    public Classroom createClassroom(Classroom classroom){
        return repository.save(classroom);
    }

    public Iterable<Classroom> createClassroom(List<Classroom> classrooms){
        return repository.saveAll(classrooms);
    }

    public Classroom updateClassroom(Long id, Classroom classroom){
        classroom.setId(id);
        return repository.save(classroom);
    }

    public void deleteClassroom(Long id){
        repository.deleteById(id);
    }
}
