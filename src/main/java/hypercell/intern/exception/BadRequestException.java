package hypercell.intern.exception;

import org.springframework.http.HttpStatus;

public class BadRequestException extends ApiException {
    public final HttpStatus httpStatus;

    public BadRequestException(ErrorCode errorCode) {
        super(errorCode);
        this.httpStatus = HttpStatus.BAD_REQUEST;
    }
}
