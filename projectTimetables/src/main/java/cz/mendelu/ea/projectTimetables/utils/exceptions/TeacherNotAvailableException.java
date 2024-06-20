package cz.mendelu.ea.projectTimetables.utils.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
@AllArgsConstructor
@Getter
public class TeacherNotAvailableException extends RuntimeException {

//    private int code;
    // todo enum na kody?

    private final String message = "Teacher is not available in this time.";

}
