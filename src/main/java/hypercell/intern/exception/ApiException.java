package hypercell.intern.exception;

public abstract class ApiException extends RuntimeException {
    public final ErrorDoc errorDoc;

    public ApiException(ErrorCode errorCode) {
        errorDoc = new ErrorDoc(errorCode.code, errorCode.message);
    }
}
