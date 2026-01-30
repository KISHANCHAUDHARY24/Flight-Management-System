package com;

import java.util.Date;

public class Flight {
    private String flightId;
    private String origin;
    private String destination;
    private Date departureDate;
    private int totalSeats;
    private int availableSeats;

    public Flight(String flightId, String origin, String destination, Date departureDate, int totalSeats) {
        this.flightId = flightId;
        this.origin = origin;
        this.destination = destination;
        this.departureDate = departureDate;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    // Getters and Setters (Encapsulation)
    public String getFlightId() { return flightId; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public Date getDepartureDate() { return departureDate; }
    public int getAvailableSeats() { return availableSeats; }

    public boolean bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
            return true;
        }
        return false;
    }

    public void cancelSeat() {
        if (availableSeats < totalSeats) {
            availableSeats++;
        }
    }

    @Override
    public String toString() {  // Polymorphism: Overridden method
        return "Flight{" +
                "flightId='" + flightId + '\'' +
                ", origin='" + origin + '\'' +
                ", destination='" + destination + '\'' +
                ", departureDate=" + departureDate +
                ", availableSeats=" + availableSeats +
                '}';
    }
}