package com.bookmystay.service;

import java.util.HashMap;
import java.util.Map;

/**
 * Service for searching room availability and pricing.
 * Provides read-only access to inventory data — never mutates inventory.
 * Uses defensive checks to validate room availability before any booking attempt.
 */
public class SearchService {

    private final InventoryService inventoryService;

    public SearchService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    /**
     * Displays all available rooms with pricing.
     * Only shows rooms that have at least 1 available unit.
     */
    public void displayAvailableRooms() {
        HashMap<String, Integer> counts = inventoryService.getRoomCounts();
        HashMap<String, Double> prices = inventoryService.getRoomPrices();

        System.out.println("\n============================================");
        System.out.println("       AVAILABLE ROOMS & PRICING");
        System.out.println("============================================");
        System.out.printf("%-10s | %-18s | %s%n", "Type", "Price/Night", "Available");
        System.out.println("--------------------------------------------");

        boolean hasAvailable = false;
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            String type = entry.getKey();
            int count = entry.getValue();
            if (count > 0) {
                double price = prices.getOrDefault(type, 0.0);
                System.out.printf("%-10s | Rs. %8.2f      | %d%n", type, price, count);
                hasAvailable = true;
            }
        }

        if (!hasAvailable) {
            System.out.println("  No rooms are currently available.");
        }
        System.out.println("============================================\n");
    }

    /**
     * Searches for a specific room type and displays its details.
     *
     * @param roomType the room type to search for
     */
    public void searchByType(String roomType) {
        if (!inventoryService.roomTypeExists(roomType)) {
            System.out.println("Room type '" + roomType + "' does not exist.");
            return;
        }

        int count = inventoryService.getRoomCount(roomType);
        double price = inventoryService.getRoomPrice(roomType);

        System.out.println("\n--- Search Result ---");
        System.out.println("Room Type : " + roomType);
        System.out.println("Price     : Rs. " + String.format("%.2f", price) + "/night");
        System.out.println("Available : " + count);
        System.out.println("Status    : " + (count > 0 ? "AVAILABLE" : "SOLD OUT"));
        System.out.println("---------------------\n");
    }

    /**
     * Checks if a specific room type is available for booking.
     * This is a defensive check — no mutation of inventory occurs.
     *
     * @param roomType the room type to check
     * @return true if at least 1 room of this type is available
     */
    public boolean isRoomAvailable(String roomType) {
        if (!inventoryService.roomTypeExists(roomType)) {
            return false;
        }
        return inventoryService.getRoomCount(roomType) > 0;
    }
}
