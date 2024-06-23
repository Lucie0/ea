package cz.mendelu.ea.projectTimetables.utils.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
@AllArgsConstructor
@Getter
public class WrongTimeException extends RuntimeException {

    private final String message = "Variable timeFrom must be before timeTo.";

}
