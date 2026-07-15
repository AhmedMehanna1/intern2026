package hypercell.intern.service;

import hypercell.intern.model.Orders;
import hypercell.intern.repository.OrdersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrdersRepository ordersRepository;

    public Orders create(Orders order) {
        return ordersRepository.save(order);
    }

    public List<Orders> findByEmployeeId(Long employeeId) {
        return ordersRepository.findByEmployeeId(employeeId);
    }

    public List<Orders> findAll() {
        return ordersRepository.findAll();
    }
}
