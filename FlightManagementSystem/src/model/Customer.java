package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a customer in the system.
 */
public class Customer {
    private int id;
    private String name;
    private String phone;
    private String email;          // Added for 50-59%
    private final List<Booking> bookings = new ArrayList<>();
    private boolean deleted = false; // Added for 70-79%

    /**
     * Constructor for Customer.
     * @param id ID.
     * @param name Name.
     * @param phone Phone.
     * @param email Email.
     */
    public Customer(int id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    // ────────────────────────────────────────────────
    // REQUIRED GETTERS (these were missing - added now)
    // ────────────────────────────────────────────────

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings);
    }

    public boolean isDeleted() {
        return deleted;
    }

    // ────────────────────────────────────────────────
    // SETTERS (useful ones)
    // ────────────────────────────────────────────────

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    // ────────────────────────────────────────────────
    // Booking management methods
    // ────────────────────────────────────────────────

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }

    // Optional: helpful toString for debugging
    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", deleted=" + deleted +
                ", bookingsCount=" + bookings.size() +
                '}';
    }
}