package cz.mendelu.ea.projectTimetables.utils.data;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class Seeder {

//    private final ;
//    private final ;

    public Seeder(){
        // constructor
    }

    private boolean shouldSeedData() {
        // return
        return false;
    }

    @PostConstruct
    public void seedDefaultData() {
        if (!shouldSeedData()) {
            log.info("--- Default data already seeded ---");
            return;
        }

        // else

        //...

        log.info("--- Default data seeded ---");
    }

}
