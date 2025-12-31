package com.notification.dto;

public class ReservationCreatedEvent {
    private String reservationId;
    private String restaurantId;
    private String date;

    public ReservationCreatedEvent() {}

    public ReservationCreatedEvent(String reservationId, String restaurantId, String date) {
        this.reservationId = reservationId;
        this.restaurantId = restaurantId;
        this.date = date;
    }

    public String getReservationId() { return reservationId; }
    public String getRestaurantId() { return restaurantId; }
    public String getDate() { return date; }
}
