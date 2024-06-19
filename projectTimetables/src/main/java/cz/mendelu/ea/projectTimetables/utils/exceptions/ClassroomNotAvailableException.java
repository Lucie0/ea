package cz.mendelu.ea.projectTimetables.utils.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
@AllArgsConstructor
@Getter
public class ClassroomNotAvailableException extends RuntimeException {
// todo jakou exception, aby se to odrazilo v response??

//    private String message;

}
