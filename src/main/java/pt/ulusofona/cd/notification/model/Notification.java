package pt.ulusofona.cd.notification.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String reservationId;
    public String eventType;
    public String recipient;
    public String status;
    public Instant sentAt;
    public String errorMessage;
}


