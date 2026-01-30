package commands;

import data.FlightBookingSystemData;
import main.FlightBookingSystemException;
import model.Booking;
import model.Customer;
import model.Flight;
import model.FlightBookingSystem;
import java.util.List;

public class CancelBooking implements Command {
    private final int customerId;
    private final int flightId;

    public CancelBooking(int customerId, int flightId) {
        this.customerId = customerId;
        this.flightId = flightId;
    }

    @Override
    public void execute(FlightBookingSystem fbs) throws FlightBookingSystemException {
        Customer customer = fbs.getCustomerByID(customerId);
        Flight flight = fbs.getFlightByID(flightId);

        Booking toCancel = null;
        for (Booking b : customer.getBookings()) {
            if (b.getFlight().getId() == flightId && b.getStatus() == Booking.Status.ACTIVE) {
                toCancel = b;
                break;
            }
        }
        if (toCancel == null) {
            throw new FlightBookingSystemException("No active booking found.");
        }

        toCancel.setStatus(Booking.Status.CANCELLED);
        toCancel.setFee(0.1 * toCancel.getPrice());
        flight.removePassenger(customer);

        // SAVE AFTER CANCEL
        try {
            FlightBookingSystemData.store(fbs);
            System.out.println("Booking cancelled and saved.");
        } catch (IOException ex) {
            throw new FlightBookingSystemException("Failed to save after cancel: " + ex.getMessage());
        }
    }

    @Override
    public void undo(FlightBookingSystem fbs) throws FlightBookingSystemException {
        // Optional
    }
}