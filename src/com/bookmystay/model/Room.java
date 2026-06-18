package com.bookmystay.model;

/**
 * Represents a room type in the hotel inventory.
 * Each Room has a type name, price per night, and available count.
 */
public class Room {

    private String type;
    private double pricePerNight;
    private int availableCount;

    /**
     * Constructs a Room with specified type, price, and count.
     *
     * @param type          the room type (e.g., Single, Double, Suite)
     * @param pricePerNight the price per night for this room type
     * @param availableCount the number of rooms available
     */
    public Room(String type, double pricePerNight, int availableCount) {
        this.type = type;
        this.pricePerNight = pricePerNight;
        this.availableCount = availableCount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public int getAvailableCount() {
        return availableCount;
    }

    public void setAvailableCount(int availableCount) {
        this.availableCount = availableCount;
    }

    @Override
    public String toString() {
        return String.format("%-10s | Rs. %8.2f/night | Available: %d", type, pricePerNight, availableCount);
    }
}
