package pt.ulusofona.cd.notification.dto;

public class ReservationPayload {
    public String reservationId;
    public String restaurantId;
    public String customerName;
    public String customerEmail;
    public int partySize;
    public String scheduledAt;

    public ReservationPayload() {}
}
