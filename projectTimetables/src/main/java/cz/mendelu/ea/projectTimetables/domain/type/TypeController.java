package cz.mendelu.ea.projectTimetables.domain.type;

import cz.mendelu.ea.projectTimetables.domain.teacher.Teacher;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherRequest;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherResponse;
import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherService;
import cz.mendelu.ea.projectTimetables.utils.exceptions.NotFoundException;
import cz.mendelu.ea.projectTimetables.utils.response.ArrayResponse;
import cz.mendelu.ea.projectTimetables.utils.response.ObjectResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("types")
@Validated
@Tag(
        name = "Types",
        description = "List of types of classrooms."
)
public class TypeController {
    // services
    private final TypeService typeService;

    // constructor with autowired
    @Autowired
    public TypeController(TypeService typeService){
        this.typeService = typeService;
    }

    // endpoints
    @Operation(
            summary = "Get all types.",
            description = "Get all types of classroom."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of types")
    })
    @GetMapping(value = {"","/"}, produces = "application/json")
    @Valid
    public ArrayResponse<TypeResponse> getAllTypes() {
        return ArrayResponse.of(
                typeService.getAllTypes(),
                TypeResponse::new
        );
    }

    @Operation(
            summary = "Get autocomplete of type",
            description = "Get autocomplete of type based on string."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of type containing search string.")
    })
    @GetMapping(value = "/autocomplete", produces = "application/json")
    @ResponseBody
    @Valid
    public ArrayResponse<TypeResponse> getTypeAutocomplete(@RequestParam String searchString){
        return ArrayResponse.of(
                typeService.getAutocomplete(searchString),
                TypeResponse::new
        );
    }
}
