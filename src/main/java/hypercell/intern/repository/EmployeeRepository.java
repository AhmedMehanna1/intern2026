package hypercell.intern.repository;

import hypercell.intern.model.Employee;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findBySalaryBetween(Double salaryStart, Double salaryEnd);

    @Query("delete from Employee where id = :id")
    @Modifying
    @Transactional
    int deleteEmployeeById(@Param("id") Long id);

    @Query("""
        Select e,o from Employee e left join Orders o on e.id = o.employeeId
""")
    List<Object[]> findEmployeesWithOrder();

    Optional<Employee> findByUsername(String username);
}
