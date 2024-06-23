package cz.mendelu.ea.projectTimetables.domain.purpose;

import cz.mendelu.ea.projectTimetables.utils.exceptions.NotFoundException;
import cz.mendelu.ea.projectTimetables.utils.response.ArrayResponse;
import cz.mendelu.ea.projectTimetables.utils.response.ObjectResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("purposes")
@Validated
@Tag(
        name = "Purposes",
        description = "List of purposes of classrooms."
)
public class PurposeController {
    // services
    private final PurposeService purposeService;

    // constructor with autowired
    @Autowired
    public PurposeController(PurposeService purposeService){
        this.purposeService = purposeService;
    }

    // endpoints
    //tested
    @Operation(
            summary = "Get all purposes.",
            description = "Get all purposes of classroom."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of purposes")
    })
    @GetMapping(value = {"","/"}, produces = "application/json")
    @Valid
    public ArrayResponse<PurposeResponse> getAllTypes() {
        return ArrayResponse.of(
                purposeService.getAllPurposes(),
                PurposeResponse::new,
                null
        );
    }

    //tested
    @Operation(
            summary = "Get purpose by ID",
            description = "Get one purpose by ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Purpose by ID"),
            @ApiResponse(responseCode = "404", description = "Purpose not found")
    })
    @GetMapping(value = "/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<PurposeResponse> getPurposeById(@PathVariable Long id){
        Purpose p = purposeService.getById(id).orElseThrow(() -> new NotFoundException("Purpose not found"));
        return ObjectResponse.of(
                p,
                PurposeResponse::new
        );
    }

    //tested
    @Operation(
            summary = "Get autocomplete of purpose",
            description = "Get autocomplete of purpose based on string."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of purposes containing search string.")
    })
    @GetMapping(value = "/autocomplete", produces = "application/json")
    @ResponseBody
    @Valid
    public ArrayResponse<PurposeResponse> getPurposeAutocomplete(@RequestParam("query") String searchString){
        return ArrayResponse.of(
                purposeService.getAutocomplete(searchString),
                PurposeResponse::new,
                null
        );
    }
}
