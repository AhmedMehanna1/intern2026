package hypercell.intern.controller;

import hypercell.intern.dto.EmployeeDTO;
import hypercell.intern.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeDTO.Response getById(@PathVariable Long id) {
        return employeeService.findById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        employeeService.delete(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<EmployeeDTO.Response> getAll(@RequestParam(value = "name", required = false) String name) {
        return employeeService.findAll();
    }

    @GetMapping("/order")
    @ResponseStatus(HttpStatus.OK)
    public List<?> getAllWithOrders() {
        return employeeService.findAllEmployeesWithOrders();
    }
}
