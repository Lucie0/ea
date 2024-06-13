package cz.mendelu.ea.projectTimetables.domain.purpose;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PurposeRepository extends CrudRepository<Purpose, Long> {

//    public List<Type> findTypeByNameLike(String name);
    public List<Purpose> findPurposeByNameContainsIgnoreCase(String name);

}
