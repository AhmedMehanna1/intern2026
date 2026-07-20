package hypercell.intern.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@RequestBody Object requestDto) {
    }

    @PostMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
    }

}
