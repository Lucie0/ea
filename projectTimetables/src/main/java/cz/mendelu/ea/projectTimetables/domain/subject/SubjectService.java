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
        System.out.println(subject);
        // todo proc se mi neuklada ID?
        return repository.save(subject);
    }
}
