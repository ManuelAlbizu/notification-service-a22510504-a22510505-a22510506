package pt.ulusofona.cd.notification.controller;

import org.springframework.web.bind.annotation.*;
import pt.ulusofona.cd.notification.repository.NotificationRepository;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationRepository repo;

    public NotificationController(NotificationRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Object list(@RequestParam String reservationId) {
        return repo.findAll().stream()
                .filter(n -> n.reservationId.equals(reservationId))
                .toList();
    }
}
