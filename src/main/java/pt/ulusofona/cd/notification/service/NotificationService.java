package pt.ulusofona.cd.notification.service;

import org.springframework.stereotype.Service;
import pt.ulusofona.cd.notification.dto.ReservationEventMessage;
import pt.ulusofona.cd.notification.model.Notification;
import pt.ulusofona.cd.notification.repository.NotificationRepository;

import java.time.Instant;

@Service
public class NotificationService {

    private final NotificationSender sender;
    private final NotificationRepository repo;

    public NotificationService(NotificationSender sender, NotificationRepository repo) {
        this.sender = sender;
        this.repo = repo;
    }

    public Notification notifyRestaurant(ReservationEventMessage event) {
        Notification n = new Notification();
        n.reservationId = event.payload.reservationId;
        n.eventType = event.eventType;
        n.recipient = event.payload.customerEmail;
        n.sentAt = Instant.now();

        try {
            sender.send(n.recipient, "Reservation update: " + event.eventType);
            n.status = "SENT";
        } catch (Exception e) {
            n.status = "FAILED";
            n.errorMessage = e.getMessage();
        }

        return repo.save(n);
    }
}

