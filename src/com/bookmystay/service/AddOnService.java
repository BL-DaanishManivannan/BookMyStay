package com.bookmystay.service;

import com.bookmystay.model.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service for managing add-on services attached to reservations.
 * Uses Map<String, List<Service>> for one-to-many mapping of reservation ID to services.
 * Supports flexible service attachment and cost calculation.
 */
public class AddOnService {

    // Reservation ID -> list of attached services
    private final Map<String, List<Service>> reservationServices;

    // Available add-on services catalog
    private final List<Service> availableServices;

    public AddOnService() {
        this.reservationServices = new HashMap<>();
        this.availableServices = new ArrayList<>();
        initializeDefaultServices();
    }

    /**
     * Initializes the default add-on services catalog.
     */
    private void initializeDefaultServices() {
        availableServices.add(new Service("Breakfast", 500.00));
        availableServices.add(new Service("Spa", 1500.00));
        availableServices.add(new Service("Airport Pickup", 1200.00));
        availableServices.add(new Service("Laundry", 300.00));
        availableServices.add(new Service("Room Service (Dinner)", 800.00));
    }

    /**
     * Displays the available add-on services catalog.
     */
    public void displayAvailableServices() {
        System.out.println("\n============================================");
        System.out.println("       AVAILABLE ADD-ON SERVICES");
        System.out.println("============================================");

        for (int i = 0; i < availableServices.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + availableServices.get(i));
        }
        System.out.println("============================================\n");
    }

    /**
     * Adds a service to a reservation by service index.
     *
     * @param reservationId the reservation ID to attach the service to
     * @param serviceIndex  the 1-based index from the available services catalog
     * @return true if the service was added successfully
     */
    public boolean addService(String reservationId, int serviceIndex) {
        if (serviceIndex < 1 || serviceIndex > availableServices.size()) {
            System.out.println("Invalid service selection.");
            return false;
        }

        Service service = availableServices.get(serviceIndex - 1);
        reservationServices.computeIfAbsent(reservationId, k -> new ArrayList<>()).add(service);
        System.out.println("Added '" + service.getServiceName() + "' to reservation " + reservationId + ".");
        return true;
    }

    /**
     * Gets the list of services attached to a reservation.
     *
     * @param reservationId the reservation ID
     * @return the list of services, or an empty list if none
     */
    public List<Service> getServicesForReservation(String reservationId) {
        return reservationServices.getOrDefault(reservationId, new ArrayList<>());
    }

    /**
     * Calculates the total additional cost for a reservation's services.
     *
     * @param reservationId the reservation ID
     * @return the total cost of all attached services
     */
    public double calculateAdditionalCost(String reservationId) {
        List<Service> services = getServicesForReservation(reservationId);
        double total = 0.0;
        for (Service service : services) {
            total += service.getPrice();
        }
        return total;
    }

    /**
     * Displays all services attached to a specific reservation with cost breakdown.
     *
     * @param reservationId the reservation ID
     */
    public void displayServicesForReservation(String reservationId) {
        List<Service> services = getServicesForReservation(reservationId);

        System.out.println("\n--- Services for " + reservationId + " ---");

        if (services.isEmpty()) {
            System.out.println("  No add-on services attached.");
        } else {
            for (Service service : services) {
                System.out.println("  - " + service);
            }
            System.out.println("  Total Add-On Cost: Rs. " + String.format("%.2f", calculateAdditionalCost(reservationId)));
        }
        System.out.println("------------------------------------\n");
    }

    /**
     * Gets the count of available services.
     *
     * @return number of available add-on services
     */
    public int getAvailableServicesCount() {
        return availableServices.size();
    }
}
