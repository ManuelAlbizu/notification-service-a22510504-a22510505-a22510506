package pt.ulusofona.cd.notification.dto;

import java.time.Instant;

public class ReservationEventMessage {
    public String eventType;
    public String status;
    public Instant occurredAt;
    public String traceId;
    public ReservationPayload payload;

    public ReservationEventMessage() {}
}
