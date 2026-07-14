package hypercell.intern.repository;

import hypercell.intern.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findBySalaryBetween(Double salaryStart, Double salaryEnd);
}
