package pt.ulusofona.cd.notification.model;

import java.io.Serializable;

public class ProcessedEventId implements Serializable {
    public String eventId;
    public String eventType;

    public ProcessedEventId(String eventId, String eventType) {
    }
}
