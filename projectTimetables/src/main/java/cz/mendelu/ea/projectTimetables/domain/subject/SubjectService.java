package cz.mendelu.ea.projectTimetables.domain.subject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SubjectService {

    // repository
    private final SubjectRepository repository;

    // constructor with autowired
    @Autowired
    public SubjectService(SubjectRepository subjectRepository){
        this.repository = subjectRepository;
    }

    // functions
    public List<Subject> getAllSubjects(){
        List<Subject> list = new ArrayList<>();
        repository.findAll().forEach(list::add);

        return list;
    }

    public Optional<Subject> getSubjectById(Long id){
        return repository.findById(id);
    }

    public Subject createSubject(Subject subject){
        return repository.save(subject);
    }

    public Subject updateSubject(Long id, Subject subject) {
        subject.setId(id);
        return repository.save(subject);
    }

    public void deleteSubject(Long id){
        repository.deleteById(id);
    }
}
