package com;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class FlightManager {
    private List<Flight> flights = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    // Add flight (Admin)
    public void addFlight(String origin, String destination, Date departureDate, int totalSeats) {
        String flightId = UUID.randomUUID().toString().substring(0, 8);
        Flight flight = new Flight(flightId, origin, destination, departureDate, totalSeats);
        flights.add(flight);
    }

    // Search flights
    public List<Flight> searchFlights(String origin, String destination) {
        List<Flight> results = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getOrigin().equalsIgnoreCase(origin) && f.getDestination().equalsIgnoreCase(destination) && f.getAvailableSeats() > 0) {
                results.add(f);
            }
        }
        return results;
    }

    // Book flight
    public Booking bookFlight(Flight flight, String passengerName) throws Exception {
        if (!flight.bookSeat()) {
            throw new Exception("No seats available!");
        }
        String passengerId = UUID.randomUUID().toString().substring(0, 8);
        Passenger passenger = new Passenger(passengerName, passengerId);
        String bookingId = UUID.randomUUID().toString().substring(0, 8);
        Booking booking = new Booking(bookingId, flight, passenger);
        bookings.add(booking);
        return booking;
    }

    // Cancel booking
    public void cancelBooking(String bookingId) throws Exception {
        Booking toRemove = null;
        for (Booking b : bookings) {
            if (b.getBookingId().equals(bookingId)) {
                toRemove = b;
                break;
            }
        }
        if (toRemove != null) {
            toRemove.getFlight().cancelSeat();
            bookings.remove(toRemove);
        } else {
            throw new Exception("Booking not found!");
        }
    }

    // Get all flights
    public List<Flight> getAllFlights() { return flights; }

    // Get all bookings
    public List<Booking> getAllBookings() { return bookings; }
}
