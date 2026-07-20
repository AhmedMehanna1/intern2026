package hypercell.intern.controller;

import hypercell.intern.model.Orders;
import hypercell.intern.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Orders create(@RequestBody Orders requestDto) {
        return orderService.create(requestDto);
    }

    @PostMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
    }

    @GetMapping("/employee/{employeeId}")
    public List<Orders> getByEmployeeID(@PathVariable("employeeId") Long id) {
        return orderService.findByEmployeeId(id);
    }

    @GetMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public List<Orders> getAll() {
        return orderService.findAll();
    }
}
