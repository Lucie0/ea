package cz.mendelu.ea.projectTimetables.domain.type;

import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface TypeRepository extends CrudRepository<Type, Long> {

//    public List<Type> findTypeByNameLike(String name);
    public List<Type> findTypeByNameContainsIgnoreCase(String name);

}
