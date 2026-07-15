package hypercell.intern.exception;

public enum ErrorCode {
    INVALID_EMPLOYEE_SALARY(4000, "Salary must be greater than 6000"),
    EMPLOYEE_NOT_FOUND(4001)
    ;

    public final int code;
    public final String message;

    ErrorCode(int code) {
        this.code = code;
        this.message = name();
    }

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
