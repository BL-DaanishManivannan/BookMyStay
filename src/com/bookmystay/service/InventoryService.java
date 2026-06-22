package com.bookmystay.service;

import com.bookmystay.model.Room;
import java.util.HashMap;
import java.util.Map;

/**
 * Service class for managing hotel room inventory.
 * Uses HashMap for O(1) lookup of room counts and prices.
 * Serves as the single source of truth for room availability.
 */
public class InventoryService {

    // Room type -> available count
    private final HashMap<String, Integer> roomCounts;

    // Room type -> price per night
    private final HashMap<String, Double> roomPrices;

    public InventoryService() {
        this.roomCounts = new HashMap<>();
        this.roomPrices = new HashMap<>();
        initializeDefaultRooms();
    }

    /**
     * Initializes the hotel with default room types.
     * Single: 10 rooms at Rs. 2000/night
     * Double: 8 rooms at Rs. 3500/night
     * Suite:  4 rooms at Rs. 7000/night
     */
    private void initializeDefaultRooms() {
        addRoomType("Single", 2000.00, 10);
        addRoomType("Double", 3500.00, 8);
        addRoomType("Suite", 7000.00, 4);
    }

    /**
     * Adds a new room type to the inventory.
     *
     * @param type  the room type name
     * @param price the price per night
     * @param count the number of available rooms
     */
    public void addRoomType(String type, double price, int count) {
        roomCounts.put(type, count);
        roomPrices.put(type, price);
        System.out.println("Room type '" + type + "' added: " + count + " rooms at Rs. " + String.format("%.2f", price) + "/night.");
    }

    /**
     * Updates the available count for a room type.
     *
     * @param type     the room type to update
     * @param newCount the new available count
     * @return true if update was successful, false if room type doesn't exist
     */
    public boolean updateRoomCount(String type, int newCount) {
        if (!roomCounts.containsKey(type)) {
            System.out.println("Error: Room type '" + type + "' does not exist.");
            return false;
        }
        if (newCount < 0) {
            System.out.println("Error: Room count cannot be negative.");
            return false;
        }
        roomCounts.put(type, newCount);
        System.out.println("Updated '" + type + "' count to " + newCount + ".");
        return true;
    }

    /**
     * Updates the price per night for a room type.
     *
     * @param type     the room type to update
     * @param newPrice the new price per night
     * @return true if update was successful, false if room type doesn't exist
     */
    public boolean updateRoomPrice(String type, double newPrice) {
        if (!roomPrices.containsKey(type)) {
            System.out.println("Error: Room type '" + type + "' does not exist.");
            return false;
        }
        if (newPrice < 0) {
            System.out.println("Error: Room price cannot be negative.");
            return false;
        }
        roomPrices.put(type, newPrice);
        System.out.println("Updated '" + type + "' price to Rs. " + String.format("%.2f", newPrice) + "/night.");
        return true;
    }

    /**
     * Displays the full inventory status.
     */
    public void displayInventory() {
        System.out.println("\n============================================");
        System.out.println("         ROOM INVENTORY STATUS");
        System.out.println("============================================");
        System.out.printf("%-10s | %-18s | %s%n", "Type", "Price/Night", "Available");
        System.out.println("--------------------------------------------");

        for (Map.Entry<String, Integer> entry : roomCounts.entrySet()) {
            String type = entry.getKey();
            int count = entry.getValue();
            double price = roomPrices.getOrDefault(type, 0.0);
            System.out.printf("%-10s | Rs. %8.2f      | %d%n", type, price, count);
        }
        System.out.println("============================================\n");
    }

    /**
     * Gets the available room count for a given type.
     *
     * @param type the room type
     * @return available count, or -1 if type doesn't exist
     */
    public int getRoomCount(String type) {
        return roomCounts.getOrDefault(type, -1);
    }

    /**
     * Gets the price per night for a given type.
     *
     * @param type the room type
     * @return price per night, or -1.0 if type doesn't exist
     */
    public double getRoomPrice(String type) {
        return roomPrices.getOrDefault(type, -1.0);
    }

    /**
     * Checks if a room type exists in inventory.
     *
     * @param type the room type to check
     * @return true if the room type exists
     */
    public boolean roomTypeExists(String type) {
        return roomCounts.containsKey(type);
    }

    /**
     * Gets the room counts map (read-only access for other services).
     *
     * @return the room counts HashMap
     */
    public HashMap<String, Integer> getRoomCounts() {
        return roomCounts;
    }

    /**
     * Gets the room prices map (read-only access for other services).
     *
     * @return the room prices HashMap
     */
    public HashMap<String, Double> getRoomPrices() {
        return roomPrices;
    }
}
