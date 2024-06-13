package cz.mendelu.ea.projectTimetables.domain.type;

import cz.mendelu.ea.projectTimetables.domain.teacher.Teacher;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherRequest;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherResponse;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherService;
import cz.mendelu.ea.projectTimetables.utils.exceptions.NotFoundException;
import cz.mendelu.ea.projectTimetables.utils.response.ArrayResponse;
import cz.mendelu.ea.projectTimetables.utils.response.ObjectResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("types")
@Validated
public class TypeController {
    // services
    private final TypeService typeService;

    // constructor with autowired
    @Autowired
    public TypeController(TypeService typeService){
        this.typeService = typeService;
    }

    // endpoints
    @GetMapping(value = "", produces = "application/json")
    @Valid
    public ArrayResponse<TypeResponse> getAllTypes() {
        return ArrayResponse.of(
                typeService.getAllTypes(),
                TypeResponse::new
        );
    }

    @GetMapping(value = "/autocomplete", produces = "application/json")
    @ResponseBody
    @Valid
    public ArrayResponse<TypeResponse> getTypeAutocomplete(@RequestParam("query") String searchString){
        return ArrayResponse.of(
                typeService.getAutocomplete(searchString),
                TypeResponse::new
        );
    }
}
