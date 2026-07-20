package hypercell.intern.service;

import hypercell.intern.dto.EmployeeDTO;
import hypercell.intern.exception.ApiException;
import hypercell.intern.exception.BadRequestException;
import hypercell.intern.exception.ErrorCode;
import hypercell.intern.exception.NotFoundException;
import hypercell.intern.model.Employee;
import hypercell.intern.model.Orders;
import hypercell.intern.repository.EmployeeRepository;
import hypercell.intern.repository.OrdersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final OrdersRepository ordersRepository;
    private final PasswordEncoder passwordEncoder;

    public EmployeeDTO.Response create(EmployeeDTO.Request request) {
        if (request.salary() < 6000) {
            throw new BadRequestException(ErrorCode.INVALID_EMPLOYEE_SALARY);
        }
        Employee employee = Employee.builder()
                .name(request.name())
                .salary(request.salary())
                .department(request.department())
                .role(request.role())
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .build();
        employeeRepository.save(employee);
        return new EmployeeDTO.Response(employee.getId(), employee.getName(), employee.getSalary(),employee.getDepartment(), new ArrayList<>(),employee.getRole(), employee.getUsername());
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

        Employee employee = employeeRepository.findById(id).orElse(null);
        List<Orders> orders = ordersRepository.findByEmployeeId(id);
//        try {
//            Thread.sleep(15000);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
        return new EmployeeDTO.Response(employee.getId(), employee.getName(), employee.getSalary(),employee.getDepartment(), orders, employee.getRole(), employee.getUsername());
    }

    public void delete(Long id) {
        int affectedRows = employeeRepository.deleteEmployeeById(id);
        if (affectedRows == 0) {
            throw new NotFoundException(ErrorCode.EMPLOYEE_NOT_FOUND);
        }
    }

    public List<EmployeeDTO.Response> findAll() {
        return employeeRepository.findAll().stream()
                .map(e -> new EmployeeDTO.Response(e.getId(), e.getName(), e.getSalary(), e.getDepartment(), new ArrayList<>(), e.getRole(), e.getUsername()))
                .toList();
    }

    public List<?> findAllEmployeesWithOrders() {
        HashMap<Long, Employee> employeesHash = new HashMap<>();
        for (Object[] e : employeeRepository.findEmployeesWithOrder()) {
            Employee emp = (Employee) e[0];
            Orders order = (Orders) e[1];
            employeesHash.putIfAbsent(emp.getId(), emp);
            employeesHash.get(emp.getId()).getOrders().add(order);
        }
        List<EmployeeDTO.Response> employees = employeesHash.values().stream()
                .map(e -> new EmployeeDTO.Response(e.getId(), e.getName(), e.getSalary(), e.getDepartment(), e.getOrders(), e.getRole(), e.getUsername()))
                .toList();
//
//        List<EmployeeDTO.Response> employees = employeeRepository.findEmployeesWithOrder()
//                .stream()
//                .collect(Collectors.groupingBy(row -> (Employee) row[0]))
//                .entrySet()
//                .stream()
//                .map(entry -> {
//                    Employee employee = entry.getKey();
//
//                    List<Orders> orders = entry.getValue()
//                            .stream()
//                            .map(row -> (Orders) row[1])
//                            .toList();
//
//                    return new EmployeeDTO.Response(
//                            employee.getId(),
//                            employee.getName(),
//                            employee.getSalary(),
//                            employee.getDepartment(),
//                            orders
//                    );
//                })
//                .toList();
        return employees;
    }
}
