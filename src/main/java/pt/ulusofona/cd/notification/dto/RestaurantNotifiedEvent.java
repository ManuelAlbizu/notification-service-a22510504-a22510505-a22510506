package pt.ulusofona.cd.notification.dto;

import java.time.Instant;
import java.util.UUID;

public class RestaurantNotifiedEvent {
    public String eventType = "restaurant.notified";
    public String status;
    public Instant occurredAt = Instant.now();
    public String traceId;
    public NotificationPayload payload;

    public RestaurantNotifiedEvent(String status, String traceId, NotificationPayload payload) {
        this.status = status;
        this.traceId = traceId != null ? traceId : UUID.randomUUID().toString();
        this.payload = payload;
    }
}
