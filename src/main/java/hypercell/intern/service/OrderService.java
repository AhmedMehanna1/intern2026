package hypercell.intern.service;

import hypercell.intern.model.Orders;
import hypercell.intern.repository.OrdersRepository;
import hypercell.intern.model.Order;
import hypercell.intern.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrdersRepository ordersRepository;
    private final NotificationService notificationService;
    private final EmployeeRepository employeeRepository;

    public Orders create(Orders order) {
        return ordersRepository.save(order);
    }
    
    public void place() {
        Order order = new Order();
        order.setEmployee(employeeRepository.getReferenceById(1L));
        // todo: call x(order) needs employee
        throw new UnsupportedOperationException();
    }

    public List<Orders> findByEmployeeId(Long employeeId) {
        return ordersRepository.findByEmployeeId(employeeId);
    }

    public List<Orders> findAll() {
        return ordersRepository.findAll();
    }
}
