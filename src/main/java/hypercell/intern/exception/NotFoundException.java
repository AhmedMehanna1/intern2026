package hypercell.intern.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends ApiException {
    public final HttpStatus httpStatus;

    public NotFoundException(ErrorCode errorCode) {
        super(errorCode);
        this.httpStatus = HttpStatus.NOT_FOUND;
    }
}
