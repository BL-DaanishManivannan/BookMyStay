package com.bookmystay.service;

import com.bookmystay.model.Reservation;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Service for managing the booking request queue.
 * Implements First-Come-First-Served (FIFO) ordering using a LinkedList-backed Queue.
 * Ensures fair allocation by processing requests in arrival order.
 */
public class BookingQueueService {

    private final Queue<Reservation> bookingQueue;

    public BookingQueueService() {
        this.bookingQueue = new LinkedList<>();
    }

    /**
     * Adds a booking request to the end of the queue.
     *
     * @param reservation the reservation request to enqueue
     */
    public void enqueueBooking(Reservation reservation) {
        bookingQueue.offer(reservation);
        System.out.println("Booking request " + reservation.getReservationId()
                + " added to queue. Position: " + bookingQueue.size());
    }

    /**
     * Retrieves and removes the next booking request from the queue.
     *
     * @return the next reservation, or null if the queue is empty
     */
    public Reservation dequeueBooking() {
        Reservation next = bookingQueue.poll();
        if (next == null) {
            System.out.println("No pending booking requests in the queue.");
        }
        return next;
    }

    /**
     * Peeks at the next booking request without removing it.
     *
     * @return the next reservation, or null if the queue is empty
     */
    public Reservation peekNext() {
        return bookingQueue.peek();
    }

    /**
     * Gets the current size of the booking queue.
     *
     * @return number of pending requests
     */
    public int getQueueSize() {
        return bookingQueue.size();
    }

    /**
     * Checks if the booking queue is empty.
     *
     * @return true if no pending requests
     */
    public boolean isEmpty() {
        return bookingQueue.isEmpty();
    }

    /**
     * Displays all pending booking requests in the queue.
     */
    public void displayQueue() {
        System.out.println("\n============================================");
        System.out.println("       PENDING BOOKING REQUESTS");
        System.out.println("============================================");

        if (bookingQueue.isEmpty()) {
            System.out.println("  No pending booking requests.");
        } else {
            int position = 1;
            for (Reservation r : bookingQueue) {
                System.out.println("  #" + position + " " + r);
                position++;
            }
        }
        System.out.println("============================================\n");
    }
}
