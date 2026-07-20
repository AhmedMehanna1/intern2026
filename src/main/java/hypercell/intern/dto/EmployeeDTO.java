package hypercell.intern.dto;

import hypercell.intern.model.Orders;
import hypercell.intern.model.enums.Role;

import java.util.List;

public abstract class EmployeeDTO {
    public record Request(String name, Double salary, String department, Role role,String username,String password) {
    }

    public record Response(Long id, String name, Double salary, String department, List<Orders> orders, Role role,String username) {
    }
}
