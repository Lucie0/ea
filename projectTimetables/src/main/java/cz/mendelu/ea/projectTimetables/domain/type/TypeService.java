package cz.mendelu.ea.projectTimetables.domain.type;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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
        List<Type> list = new ArrayList<>();
        repository.findAll().forEach(list::add);

        return list;
    }

    public List<Type> getAutocomplete(String searchString){
        System.out.println(searchString);
        List<Type> list = new ArrayList<>();
        repository.findTypeByNameContainsIgnoreCase(searchString).forEach(list::add);

        return list;
    }

    public void createType(Type type){
        repository.save(type);
    }

}
