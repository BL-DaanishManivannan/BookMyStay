package com.bookmystay.service;

import com.bookmystay.model.Reservation;
import java.util.ArrayList;
import java.util.List;

/**
 * Service for maintaining booking history and generating reports.
 * Uses List<Reservation> for ordered, chronological storage of all bookings.
 * Supports history lookup, cancellation, and report generation.
 */
public class BookingHistoryService {

    // Chronological list of all confirmed/cancelled reservations
    private final List<Reservation> bookingHistory;

    private final InventoryService inventoryService;

    public BookingHistoryService(InventoryService inventoryService) {
        this.bookingHistory = new ArrayList<>();
        this.inventoryService = inventoryService;
    }

    /**
     * Adds a confirmed reservation to the booking history.
     *
     * @param reservation the confirmed reservation to record
     */
    public void addToHistory(Reservation reservation) {
        bookingHistory.add(reservation);
    }

    /**
     * Cancels a reservation by ID and restores the room to inventory.
     *
     * @param reservationId the reservation ID to cancel
     * @return true if the reservation was found and cancelled
     */
    public boolean cancelReservation(String reservationId) {
        for (Reservation reservation : bookingHistory) {
            if (reservation.getReservationId().equals(reservationId)) {
                if ("CANCELLED".equals(reservation.getStatus())) {
                    System.out.println("Reservation " + reservationId + " is already cancelled.");
                    return false;
                }

                reservation.setStatus("CANCELLED");

                // Restore room count to inventory
                String roomType = reservation.getRoomType();
                int currentCount = inventoryService.getRoomCount(roomType);
                if (currentCount >= 0) {
                    inventoryService.updateRoomCount(roomType, currentCount + 1);
                }

                System.out.println("Reservation " + reservationId + " has been CANCELLED.");
                System.out.println("Room restored to '" + roomType + "' inventory.");
                return true;
            }
        }

        System.out.println("Reservation " + reservationId + " not found in history.");
        return false;
    }

    /**
     * Retrieves the full booking history.
     *
     * @return the list of all reservations
     */
    public List<Reservation> getHistory() {
        return bookingHistory;
    }

    /**
     * Displays the full booking history.
     */
    public void displayHistory() {
        System.out.println("\n============================================");
        System.out.println("         BOOKING HISTORY");
        System.out.println("============================================");

        if (bookingHistory.isEmpty()) {
            System.out.println("  No booking history available.");
        } else {
            for (Reservation reservation : bookingHistory) {
                System.out.println("  " + reservation);
            }
        }
        System.out.println("============================================\n");
    }

    /**
     * Generates a summary report of all bookings.
     * Shows total bookings, confirmed, cancelled, and rejected counts.
     */
    public void generateReport() {
        int total = bookingHistory.size();
        int confirmed = 0;
        int cancelled = 0;
        int rejected = 0;

        for (Reservation reservation : bookingHistory) {
            switch (reservation.getStatus()) {
                case "CONFIRMED":
                    confirmed++;
                    break;
                case "CANCELLED":
                    cancelled++;
                    break;
                case "REJECTED":
                    rejected++;
                    break;
            }
        }

        System.out.println("\n=============================================");
        System.out.println("         BOOKING REPORT");
        System.out.println("=============================================");
        System.out.println("  Total Bookings  : " + total);
        System.out.println("  Confirmed       : " + confirmed);
        System.out.println("  Cancelled       : " + cancelled);
        System.out.println("  Rejected        : " + rejected);
        System.out.println("=============================================");

        if (!bookingHistory.isEmpty()) {
            System.out.println("\n  --- Detailed Breakdown ---");
            for (Reservation reservation : bookingHistory) {
                System.out.println("  " + reservation);
            }
        }
        System.out.println("=============================================\n");
    }
}
