package hypercell.intern.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final NotificationService notificationService;

    public void place() {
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
