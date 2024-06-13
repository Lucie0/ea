package cz.mendelu.ea.projectTimetables.domain.purpose;

import cz.mendelu.ea.projectTimetables.utils.response.ArrayResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("purposes")
@Validated
public class PurposeController {
    // services
    private final PurposeService purposeService;

    // constructor with autowired
    @Autowired
    public PurposeController(PurposeService purposeService){
        this.purposeService = purposeService;
    }

    // endpoints
    @GetMapping(value = {"","/"}, produces = "application/json")
    @Valid
    public ArrayResponse<PurposeResponse> getAllTypes() {
        return ArrayResponse.of(
                purposeService.getAllPurposes(),
                PurposeResponse::new
        );
    }

    @GetMapping(value = "/autocomplete", produces = "application/json")
    @ResponseBody
    @Valid
    public ArrayResponse<PurposeResponse> getPurposeAutocomplete(@RequestParam("query") String searchString){
        return ArrayResponse.of(
                purposeService.getAutocomplete(searchString),
                PurposeResponse::new
        );
    }
}
