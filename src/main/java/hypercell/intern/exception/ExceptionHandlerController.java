package hypercell.intern.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandlerController {
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorDoc> handleBadRequestException(BadRequestException e) {
        return new ResponseEntity<>(e.errorDoc, e.httpStatus);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorDoc> handleNotFoundException(NotFoundException e) {
        return new ResponseEntity<>(e.errorDoc, e.httpStatus);
    }
}
