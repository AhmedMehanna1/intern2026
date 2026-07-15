package hypercell.intern.service;

import hypercell.intern.model.Order;
import hypercell.intern.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final NotificationService notificationService;
    private final EmployeeRepository employeeRepository;

    public void place() {
        Order order = new Order();
        order.setEmployee(employeeRepository.getReferenceById(1L));
        // todo: call x(order) needs employee
        throw new UnsupportedOperationException();
    }

    public void cancel() {
        throw new UnsupportedOperationException();
    }

    public void track() {
        throw new UnsupportedOperationException();
    }

    public void findAll() {
        throw new UnsupportedOperationException();
    }
}
