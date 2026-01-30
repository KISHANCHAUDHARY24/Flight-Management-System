package com;

import java.util.Date;

public class Booking {
    private String bookingId;
    private Flight flight;
    private Passenger passenger;
    private Date bookingDate;

    public Booking(String bookingId, Flight flight, Passenger passenger) {
        this.bookingId = bookingId;
        this.flight = flight;
        this.passenger = passenger;
        this.bookingDate = new Date();
    }

    // Getters
    public String getBookingId() { return bookingId; }
    public Flight getFlight() { return flight; }
    public Passenger getPassenger() { return passenger; }
    public Date getBookingDate() { return bookingDate; }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId='" + bookingId + '\'' +
                ", flight=" + flight.getFlightId() +
                ", passenger=" + passenger.getPassengerId() +
                ", bookingDate=" + bookingDate +
                '}';
    }
}
