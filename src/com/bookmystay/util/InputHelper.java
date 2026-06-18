package com.bookmystay.util;

import java.util.Scanner;

/**
 * Utility class for handling user input via Scanner.
 * Provides safe methods for reading different data types.
 */
public class InputHelper {

    private final Scanner scanner;

    public InputHelper() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Reads a string input from the user with a prompt.
     *
     * @param prompt the message to display before reading input
     * @return the user's string input
     */
    public String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Reads an integer input with validation.
     *
     * @param prompt the message to display before reading input
     * @return the user's integer input
     */
    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    /**
     * Reads a double input with validation.
     *
     * @param prompt the message to display before reading input
     * @return the user's double input
     */
    public double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    /**
     * Closes the underlying scanner resource.
     */
    public void close() {
        scanner.close();
    }
}
