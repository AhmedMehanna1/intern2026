package hypercell.intern.service;

import hypercell.intern.dto.EmployeeDTO;
import hypercell.intern.model.Employee;
import hypercell.intern.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeDTO.Response create(EmployeeDTO.Request request) {
        if (request.salary() < 6000) {
            throw new RuntimeException("Salary must be greater than 6000");
        }
        Employee employee = Employee.builder()
                .name(request.name())
                .salary(request.salary())
                .build();
        employeeRepository.save(employee);
        return new EmployeeDTO.Response(employee.getId(), employee.getName(), employee.getSalary());
    }

    public EmployeeDTO.Response findById(Long id) {
//        Optional<Employee> employee = employeeRepository.findById(id);
//        try {
//            Thread.sleep(15000);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//        return employee
//                .map(e -> new EmployeeDTO.Response(e.getId(), e.getName(), e.getSalary()))
//                .orElseThrow(() -> new RuntimeException("Employee with id " + id + " not found"));

        Employee employee = employeeRepository.getReferenceById(id);
        try {
            Thread.sleep(15000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return new EmployeeDTO.Response(employee.getId(), employee.getName(), employee.getSalary());
    }

    public void delete(Long id) {
        int affectedRows = employeeRepository.deleteEmployeeById(id);
        if (affectedRows == 0) {
            throw new RuntimeException("Employee with id " + id + " does not exist");
        }
    }

    public List<EmployeeDTO.Response> findAll() {
        return employeeRepository.findAll().stream()
                .map(e -> new EmployeeDTO.Response(e.getId(), e.getName(), e.getSalary()))
                .toList();
    }
}
