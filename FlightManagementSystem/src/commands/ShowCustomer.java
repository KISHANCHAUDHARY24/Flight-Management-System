package commands;

import main.FlightBookingSystemException;
import model.Booking;
import model.Customer;
import model.FlightBookingSystem;
import java.util.List;

/**
 * Shows customer details.
 */
public class ShowCustomer implements Command {
    private final int customerId;

    public ShowCustomer(int customerId) {
        this.customerId = customerId;
    }

    @Override
    public void execute(FlightBookingSystem fbs) throws FlightBookingSystemException {
        Customer customer = fbs.getCustomerByID(customerId);
        System.out.println("Customer #" + customer.getId() + " " + customer.getName() + " - Phone: " + customer.getPhone() + " - Email: " + customer.getEmail());
        List<Booking> bookings = customer.getBookings();
        if (bookings.isEmpty()) {
            System.out.println("No bookings.");
        } else {
            System.out.println("Bookings:");
            for (Booking booking : bookings) {
                System.out.println("#" + booking.getId() + " for " + booking.getFlight().getDetailsShort() + " on " + booking.getBookingDate() + " - Price: $" + booking.getPrice() + " Fee: $" + booking.getFee() + " Status: " + booking.getStatus());
            }
        }
    }

    @Override
    public void undo(FlightBookingSystem fbs) {
        // No op
    }
}