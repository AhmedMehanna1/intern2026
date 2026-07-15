package hypercell.intern.dto;

import hypercell.intern.model.Orders;

import java.util.List;

public abstract class EmployeeDTO {
    public record Request(String name, Double salary,String department) {
    }

    public record Response(Long id, String name, Double salary, String department, List<Orders> orders) {
    }
}
