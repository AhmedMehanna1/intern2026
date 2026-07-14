package hypercell.intern.dto;

public abstract class EmployeeDTO {
    public record Request(String name, Double salary) {
    }

    public record Response(Long id, String name, Double salary) {
    }
}
