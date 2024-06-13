package cz.mendelu.ea.projectTimetables.domain.purpose;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
        List<Purpose> list = new ArrayList<>();
        repository.findAll().forEach(list::add);

        return list;
    }

    public List<Purpose> getAutocomplete(String searchString){
        System.out.println(searchString);
        List<Purpose> list = new ArrayList<>();
        repository.findPurposeByNameContainsIgnoreCase(searchString).forEach(list::add);

        return list;
    }

    public Optional<Purpose> getById(Long id){
        return repository.findById(id);
    }

    public void createPurpose(Purpose purpose) {
        repository.save(purpose);
    }
}
