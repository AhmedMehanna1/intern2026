package hypercell.intern;

import hypercell.intern.model.Employee;
import hypercell.intern.repository.EmployeeRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.lang.reflect.Method;

@SpringBootApplication
public class InternApplication {

    public static void main(String[] args) {
//        SpringApplication.run(InternApplication.class, args);
        Method[] methods = EmployeeRepository.class.getDeclaredMethods();
        Employee.class.getMethods();

        for (Method method : methods) {
            System.out.println(method.getName());
        }
    }

}
