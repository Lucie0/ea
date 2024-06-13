package cz.mendelu.ea.projectTimetables.domain.scheduleAction;

import cz.mendelu.ea.projectTimetables.domain.purpose.Purpose;
import cz.mendelu.ea.projectTimetables.domain.purpose.PurposeRepository;
import cz.mendelu.ea.projectTimetables.utils.exceptions.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ScheduleActionService {
    // repository
    private final ScheduleActionRepository repository;

    // constructor
    @Autowired
    public ScheduleActionService(ScheduleActionRepository repository){
        this.repository = repository;
    }

    // functions
    public List<ScheduleAction> getAllScheduleActions(){
        List<ScheduleAction> list = new ArrayList<>();
        repository.findAll().forEach(list::add);

        return list;
    }

    public Optional<ScheduleAction> getById(Long id){
        return repository.findById(id);
    }

    public ScheduleAction createScheduleAction(ScheduleAction scheduleAction){
        System.out.println(scheduleAction);
        return repository.save(scheduleAction);
    }


}
