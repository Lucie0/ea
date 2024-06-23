package cz.mendelu.ea.projectTimetables.domain.purpose;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class PurposeService {
    // repository
    private final PurposeRepository repository;

    // constructor
    @Autowired
    public PurposeService(PurposeRepository repository){
        this.repository = repository;
    }

    // functions
    public List<Purpose> getAllPurposes(){
        return StreamSupport.stream(repository.findAll().spliterator(), false).collect(Collectors.toList());
    }

    public List<Purpose> getAutocomplete(String searchString){
        return StreamSupport.stream(repository.findPurposeByNameContainsIgnoreCase(searchString).spliterator(), false).collect(Collectors.toList());
    }

    public Optional<Purpose> getById(Long id){
        return repository.findById(id);
    }

    public void createPurpose(Purpose purpose) {
        repository.save(purpose);
    }
}
