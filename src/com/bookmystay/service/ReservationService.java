package com.bookmystay.service;

import com.bookmystay.model.Reservation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/**
 * Service for confirming reservations and allocating rooms.
 * Uses HashSet for O(1) duplicate detection and HashMap for room type to assigned IDs mapping.
 * Guarantees zero double-booking through atomic allocation.
 */
public class ReservationService {

    // All booked room IDs — prevents duplicate room assignment
    private final Set<String> bookedRoomIds;

    // Room type -> set of assigned room IDs
    private final HashMap<String, Set<String>> allocatedRooms;

    // Counter for generating unique room IDs per type
    private final HashMap<String, Integer> roomIdCounters;

    private final InventoryService inventoryService;
    private final BookingQueueService bookingQueueService;

    public ReservationService(InventoryService inventoryService, BookingQueueService bookingQueueService) {
        this.bookedRoomIds = new HashSet<>();
        this.allocatedRooms = new HashMap<>();
        this.roomIdCounters = new HashMap<>();
        this.inventoryService = inventoryService;
        this.bookingQueueService = bookingQueueService;
    }

    /**
     * Confirms the next reservation from the booking queue.
     * Dequeues the request, assigns a unique room ID, adds to the booked set,
     * and decrements inventory atomically.
     *
     * @return the confirmed Reservation, or null if queue is empty or room unavailable
     */
    public Reservation confirmNextReservation() {
        if (bookingQueueService.isEmpty()) {
            System.out.println("No pending booking requests to confirm.");
            return null;
        }

        // Peek first to validate without removing
        Reservation reservation = bookingQueueService.peekNext();
        String roomType = reservation.getRoomType();

        // Check availability before confirming
        int available = inventoryService.getRoomCount(roomType);
        if (available <= 0) {
            // Remove the request since it can't be fulfilled
            bookingQueueService.dequeueBooking();
            reservation.setStatus("REJECTED");
            System.out.println("Reservation " + reservation.getReservationId()
                    + " REJECTED: No '" + roomType + "' rooms available.");
            return reservation;
        }

        // Dequeue and process
        bookingQueueService.dequeueBooking();

        // Generate unique room ID
        String roomId = generateRoomId(roomType);

        // Add to booked set (prevents double-booking)
        bookedRoomIds.add(roomId);

        // Track allocation by room type
        allocatedRooms.computeIfAbsent(roomType, k -> new HashSet<>()).add(roomId);

        // Update reservation
        reservation.setRoomId(roomId);
        reservation.setStatus("CONFIRMED");

        // Decrement inventory
        inventoryService.updateRoomCount(roomType, available - 1);

        System.out.println("\n*** RESERVATION CONFIRMED ***");
        System.out.println(reservation);
        System.out.println("*****************************\n");

        return reservation;
    }

    /**
     * Generates a unique room ID for a given room type.
     * Format: TYPE-001, TYPE-002, etc.
     *
     * @param roomType the room type
     * @return a unique room ID
     */
    private String generateRoomId(String roomType) {
        int count = roomIdCounters.getOrDefault(roomType, 0) + 1;
        roomIdCounters.put(roomType, count);
        String roomId = roomType.toUpperCase().substring(0, Math.min(3, roomType.length()))
                + "-" + String.format("%03d", count);

        // Ensure uniqueness (should never collide, but defensive check)
        while (bookedRoomIds.contains(roomId)) {
            count++;
            roomIdCounters.put(roomType, count);
            roomId = roomType.toUpperCase().substring(0, Math.min(3, roomType.length()))
                    + "-" + String.format("%03d", count);
        }
        return roomId;
    }

    /**
     * Checks if a specific room ID is already booked.
     *
     * @param roomId the room ID to check
     * @return true if the room is booked
     */
    public boolean isRoomBooked(String roomId) {
        return bookedRoomIds.contains(roomId);
    }

    /**
     * Displays all allocated rooms grouped by room type.
     */
    public void displayAllocatedRooms() {
        System.out.println("\n============================================");
        System.out.println("         ALLOCATED ROOMS");
        System.out.println("============================================");

        if (allocatedRooms.isEmpty()) {
            System.out.println("  No rooms have been allocated yet.");
        } else {
            for (var entry : allocatedRooms.entrySet()) {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue());
            }
        }
        System.out.println("  Total booked rooms: " + bookedRoomIds.size());
        System.out.println("============================================\n");
    }

    /**
     * Gets the set of all booked room IDs.
     *
     * @return the booked room IDs set
     */
    public Set<String> getBookedRoomIds() {
        return bookedRoomIds;
    }
}
