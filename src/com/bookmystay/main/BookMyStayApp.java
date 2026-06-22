package com.bookmystay.main;

import com.bookmystay.model.Reservation;
import com.bookmystay.service.AddOnService;
import com.bookmystay.service.BookingHistoryService;
import com.bookmystay.service.BookingQueueService;
import com.bookmystay.service.InventoryService;
import com.bookmystay.service.ReservationService;
import com.bookmystay.service.SearchService;
import com.bookmystay.util.InputHelper;

/**
 * BookMyStay - Hotel Booking Management System
 * 
 * Main entry point that creates service objects, invokes methods,
 * and displays output. Business logic resides in service classes.
 */
public class BookMyStayApp {

    private final InventoryService inventoryService;
    private final SearchService searchService;
    private final BookingQueueService bookingQueueService;
    private final ReservationService reservationService;
    private final AddOnService addOnService;
    private final BookingHistoryService bookingHistoryService;
    private final InputHelper input;

    public BookMyStayApp() {
        this.inventoryService = new InventoryService();
        this.searchService = new SearchService(inventoryService);
        this.bookingQueueService = new BookingQueueService();
        this.reservationService = new ReservationService(inventoryService, bookingQueueService);
        this.addOnService = new AddOnService();
        this.bookingHistoryService = new BookingHistoryService(inventoryService);
        this.input = new InputHelper();
    }

    /**
     * Displays the welcome banner.
     */
    private void displayWelcome() {
        System.out.println("==============================================");
        System.out.println("       Welcome to BookMyStay App");
        System.out.println("   Hotel Booking Management System");
        System.out.println("==============================================");
        System.out.println();
    }

    /**
     * Displays the main menu and returns user choice.
     *
     * @return the user's menu selection
     */
    private int showMainMenu() {
        System.out.println("---------- MAIN MENU ----------");
        System.out.println("1. View Room Inventory");
        System.out.println("2. Add Room Type");
        System.out.println("3. Update Room Count");
        System.out.println("4. Update Room Price");
        System.out.println("5. Search Available Rooms");
        System.out.println("6. Search by Room Type");
        System.out.println("7. Request Booking");
        System.out.println("8. View Booking Queue");
        System.out.println("9. Confirm Next Booking");
        System.out.println("10. View Allocated Rooms");
        System.out.println("11. Add Services to Reservation");
        System.out.println("12. View Reservation Services");
        System.out.println("13. View Booking History");
        System.out.println("14. Cancel Reservation");
        System.out.println("15. Generate Report");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        return input.readInt("Enter your choice: ");
    }

    /**
     * Runs the main application loop.
     */
    public void run() {
        displayWelcome();

        boolean running = true;
        while (running) {
            int choice = showMainMenu();

            switch (choice) {
                case 1:
                    inventoryService.displayInventory();
                    break;

                case 2:
                    handleAddRoomType();
                    break;

                case 3:
                    handleUpdateRoomCount();
                    break;

                case 4:
                    handleUpdateRoomPrice();
                    break;

                case 5:
                    searchService.displayAvailableRooms();
                    break;

                case 6:
                    handleSearchByType();
                    break;

                case 7:
                    handleRequestBooking();
                    break;

                case 8:
                    bookingQueueService.displayQueue();
                    break;

                case 9:
                    handleConfirmBooking();
                    break;

                case 10:
                    reservationService.displayAllocatedRooms();
                    break;

                case 11:
                    handleAddServices();
                    break;

                case 12:
                    handleViewServices();
                    break;

                case 13:
                    bookingHistoryService.displayHistory();
                    break;

                case 14:
                    handleCancelReservation();
                    break;

                case 15:
                    bookingHistoryService.generateReport();
                    break;

                case 0:
                    System.out.println("\nThank you for using BookMyStay. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }

        input.close();
    }

    /**
     * Handles adding a new room type via user input.
     */
    private void handleAddRoomType() {
        String type = input.readString("Enter room type name: ");
        double price = input.readDouble("Enter price per night (Rs.): ");
        int count = input.readInt("Enter number of rooms: ");
        inventoryService.addRoomType(type, price, count);
        System.out.println();
    }

    /**
     * Handles updating room count via user input.
     */
    private void handleUpdateRoomCount() {
        inventoryService.displayInventory();
        String type = input.readString("Enter room type to update: ");
        int newCount = input.readInt("Enter new room count: ");
        inventoryService.updateRoomCount(type, newCount);
        System.out.println();
    }

    /**
     * Handles updating room price via user input.
     */
    private void handleUpdateRoomPrice() {
        inventoryService.displayInventory();
        String type = input.readString("Enter room type to update: ");
        double newPrice = input.readDouble("Enter new price per night (Rs.): ");
        inventoryService.updateRoomPrice(type, newPrice);
        System.out.println();
    }

    /**
     * Handles searching for a specific room type.
     */
    private void handleSearchByType() {
        String type = input.readString("Enter room type to search: ");
        searchService.searchByType(type);
    }

    /**
     * Handles a new booking request — validates availability then enqueues.
     */
    private void handleRequestBooking() {
        searchService.displayAvailableRooms();
        String roomType = input.readString("Enter room type to book: ");

        if (!searchService.isRoomAvailable(roomType)) {
            System.out.println("Sorry, '" + roomType + "' rooms are not available.\n");
            return;
        }

        String guestName = input.readString("Enter guest name: ");
        Reservation reservation = new Reservation(guestName, roomType);
        bookingQueueService.enqueueBooking(reservation);
        System.out.println();
    }

    /**
     * Handles adding add-on services to a confirmed reservation.
     */
    private void handleAddServices() {
        String reservationId = input.readString("Enter reservation ID (e.g., RES-1): ");
        addOnService.displayAvailableServices();

        boolean addingMore = true;
        while (addingMore) {
            int serviceChoice = input.readInt("Select service number (0 to finish): ");
            if (serviceChoice == 0) {
                addingMore = false;
            } else {
                addOnService.addService(reservationId, serviceChoice);
            }
        }

        addOnService.displayServicesForReservation(reservationId);
    }

    /**
     * Handles viewing services attached to a reservation.
     */
    private void handleViewServices() {
        String reservationId = input.readString("Enter reservation ID (e.g., RES-1): ");
        addOnService.displayServicesForReservation(reservationId);
    }

    /**
     * Handles confirming the next booking and recording it in history.
     */
    private void handleConfirmBooking() {
        Reservation confirmed = reservationService.confirmNextReservation();
        if (confirmed != null) {
            bookingHistoryService.addToHistory(confirmed);
        }
    }

    /**
     * Handles cancelling a reservation.
     */
    private void handleCancelReservation() {
        bookingHistoryService.displayHistory();
        String reservationId = input.readString("Enter reservation ID to cancel: ");
        bookingHistoryService.cancelReservation(reservationId);
    }

    public static void main(String[] args) {
        BookMyStayApp app = new BookMyStayApp();
        app.run();
    }
}
