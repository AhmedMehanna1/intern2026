package hypercell.intern.exception;

import io.jsonwebtoken.JwtException;
import org.hibernate.PropertyValueException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandlerController {
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorDoc> handleBadRequestException(BadRequestException e) {
        return new ResponseEntity<>(e.errorDoc, e.httpStatus);
    }

    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ErrorDoc> handleJwtException(JwtException ex) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(new ErrorDoc(HttpStatus.UNAUTHORIZED.value(), "Jwt is invalid or expired"));
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorDoc> handleAuthenticationException(AuthenticationException ex) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(new ErrorDoc(
                        HttpStatus.UNAUTHORIZED.value(),
                        "Invalid username or password"
                ));
    }



    @ExceptionHandler(PropertyValueException.class)
    public ResponseEntity<?> handlePropertyValueException(PropertyValueException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
