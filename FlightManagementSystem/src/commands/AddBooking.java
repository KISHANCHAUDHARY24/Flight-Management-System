package commands;

import data.FlightBookingSystemData;
import main.FlightBookingSystemException;
import model.Booking;
import model.Customer;
import model.Flight;
import model.FlightBookingSystem;

import java.io.IOException;

public class AddBooking implements Command {
    private final int customerId;
    private final int flightId;

    public AddBooking(int customerId, int flightId) {
        this.customerId = customerId;
        this.flightId = flightId;
    }

    @Override
    public void execute(FlightBookingSystem fbs) throws FlightBookingSystemException {
        System.out.println("[DEBUG AddBooking] Starting booking for customer " + customerId + ", flight " + flightId);

        Customer customer = fbs.getCustomerByID(customerId);
        Flight flight = fbs.getFlightByID(flightId);

        if (flight.getDepartureDate().isBefore(fbs.getSystemDate())) {
            throw new FlightBookingSystemException("Cannot book past flight.");
        }

        double price = flight.getCurrentPrice(fbs.getSystemDate());
        int bookingId = fbs.getNextBookingId();
        Booking booking = new Booking(bookingId, customer, flight, fbs.getSystemDate(), price);

        customer.addBooking(booking);
        flight.addPassenger(customer);

        System.out.println("[DEBUG AddBooking] Booking created #" + bookingId + " - now saving...");

        // SAVE AFTER BOOKING + debug
        try {
            FlightBookingSystemData.store(fbs);
            System.out.println("[SUCCESS AddBooking] Booking #" + bookingId + " added and saved to files.");
        } catch (IOException ex) {
            System.out.println("[ERROR AddBooking] Failed to save booking: " + ex.getMessage());
            ex.printStackTrace(); // print full error
            throw new FlightBookingSystemException("Failed to save booking: " + ex.getMessage());
        }
    }

    @Override
    public void undo(FlightBookingSystem fbs) throws FlightBookingSystemException {
        // Optional: remove booking and passenger
        System.out.println("[DEBUG AddBooking] Undo called (not fully implemented)");
    }
}