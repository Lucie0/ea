package cz.mendelu.ea.projectTimetables.domain.type;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class TypeService {
    // repository
    private final TypeRepository repository;

    // constructor
    @Autowired
    public TypeService(TypeRepository repository){
        this.repository = repository;
    }

    // functions
    public List<Type> getAllTypes(){
        return StreamSupport.stream(repository.findAll().spliterator(), false).collect(Collectors.toList());
    }

    public List<Type> getAutocomplete(String searchString){
        return StreamSupport.stream(repository.findTypeByNameContainsIgnoreCase(searchString).spliterator(), false).collect(Collectors.toList());
    }

    public Optional<Type> getById(Long id){
        return repository.findById(id);
    }

    public void createType(Type type){
        repository.save(type);
    }

}
