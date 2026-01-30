package commands;

import data.FlightBookingSystemData;
import main.FlightBookingSystemException;
import model.Booking;
import model.Customer;
import model.Flight;
import model.FlightBookingSystem;

public class EditBooking implements Command {
    private final int bookingId;
    private final int newFlightId;

    public EditBooking(int bookingId, int newFlightId) {
        this.bookingId = bookingId;
        this.newFlightId = newFlightId;
    }

    @Override
    public void execute(FlightBookingSystem fbs) throws FlightBookingSystemException {
        Flight newFlight = fbs.getFlightByID(newFlightId);
        if (newFlight.getDepartureDate().isBefore(fbs.getSystemDate())) {
            throw new FlightBookingSystemException("Cannot update to past flight.");
        }

        Booking booking = null;
        Customer customer = null;
        for (Customer c : fbs.getAllCustomersIncludingDeleted()) {
            for (Booking b : c.getBookings()) {
                if (b.getId() == bookingId && b.getStatus() == Booking.Status.ACTIVE) {
                    booking = b;
                    customer = c;
                    break;
                }
            }
            if (booking != null) break;
        }
        if (booking == null) {
            throw new FlightBookingSystemException("Active booking not found.");
        }

        Flight oldFlight = booking.getFlight();
        oldFlight.removePassenger(customer);
        newFlight.addPassenger(customer);
        booking.setFlight(newFlight);

        double newPrice = newFlight.getCurrentPrice(fbs.getSystemDate());
        booking.setPrice(newPrice);
        booking.setFee(booking.getFee() + 0.05 * oldFlight.getCurrentPrice(fbs.getSystemDate()));

        // SAVE AFTER UPDATE
        try {
            FlightBookingSystemData.store(fbs);
            System.out.println("Booking updated and saved.");
        } catch (IOException ex) {
            throw new FlightBookingSystemException("Failed to save update: " + ex.getMessage());
        }
    }

    @Override
    public void undo(FlightBookingSystem fbs) throws FlightBookingSystemException {
        // Optional
    }
}