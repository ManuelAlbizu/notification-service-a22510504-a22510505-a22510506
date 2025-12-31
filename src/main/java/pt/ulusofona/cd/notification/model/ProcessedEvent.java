package pt.ulusofona.cd.notification.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "processed_events")
@IdClass(ProcessedEventId.class)
public class ProcessedEvent {

    @Id
    public String eventId;

    @Id
    public String eventType;

    public Instant processedAt;
}
