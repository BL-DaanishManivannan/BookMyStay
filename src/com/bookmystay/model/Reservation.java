package com.bookmystay.model;

/**
 * Represents a booking reservation request.
 * Tracks guest information, room type, status, and assigned room ID.
 */
public class Reservation {

    private static int counter = 0;

    private final String reservationId;
    private final String guestName;
    private final String roomType;
    private String roomId;
    private String status;

    /**
     * Creates a new reservation request.
     *
     * @param guestName the name of the guest
     * @param roomType  the requested room type
     */
    public Reservation(String guestName, String roomType) {
        this.reservationId = "RES-" + (++counter);
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = null;
        this.status = "PENDING";
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("[%s] Guest: %-15s | Room Type: %-8s | Room: %-8s | Status: %s",
                reservationId, guestName, roomType,
                (roomId != null ? roomId : "N/A"), status);
    }
}
