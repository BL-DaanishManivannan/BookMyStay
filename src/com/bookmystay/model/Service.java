package com.bookmystay.model;

/**
 * Represents an add-on service that can be attached to a reservation.
 * Examples: Breakfast, Spa, Airport Pickup.
 */
public class Service {

    private final String serviceName;
    private final double price;

    /**
     * Creates a new add-on service.
     *
     * @param serviceName the name of the service
     * @param price       the price for this service
     */
    public Service(String serviceName, double price) {
        this.serviceName = serviceName;
        this.price = price;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("%s (Rs. %.2f)", serviceName, price);
    }
}
