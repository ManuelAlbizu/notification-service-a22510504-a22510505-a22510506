package pt.ulusofona.cd.notification.dto;

public class NotificationPayload {

    public Long notificationId;
    public String reservationId;
    public String recipient;

    public NotificationPayload() {}

    public NotificationPayload(Long notificationId, String reservationId, String recipient) {
        this.notificationId = notificationId;
        this.reservationId = reservationId;
        this.recipient = recipient;
    }
}

