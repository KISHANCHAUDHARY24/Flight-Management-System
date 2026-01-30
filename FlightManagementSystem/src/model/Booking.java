package model;

import java.time.LocalDate;

/**
 * Represents a booking.
 */
public class Booking {
    private int id;
    private Customer customer;
    private Flight flight;
    private LocalDate bookingDate;
    private Status status = Status.ACTIVE; // Added for cancel status
    private double price; // Added for price storage
    private double fee = 0.0; // Added for fees

    public enum Status { ACTIVE, CANCELLED }

    /**
     * Constructor for Booking.
     * @param id ID.
     * @param customer Customer.
     * @param flight Flight.
     * @param bookingDate Date.
     * @param price Price at booking time.
     */
    public Booking(int id, Customer customer, Flight flight, LocalDate bookingDate, double price) {
        this.id = id;
        this.customer = customer;
        this.flight = flight;
        this.bookingDate = bookingDate;
        this.price = price;
    }

    // Getters and Setters...

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }
}