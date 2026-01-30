package commands;

import data.FlightBookingSystemData;
import main.FlightBookingSystemException;
import model.Customer;
import model.FlightBookingSystem;

public class DeleteCustomer implements Command {
    private final int customerId;

    public DeleteCustomer(int customerId) {
        this.customerId = customerId;
    }

    @Override
    public void execute(FlightBookingSystem fbs) throws FlightBookingSystemException {
        Customer customer = fbs.getCustomerByID(customerId);
        boolean hasActive = customer.getBookings().stream()
                .anyMatch(b -> b.getStatus() == Booking.Status.ACTIVE);
        if (hasActive) {
            throw new FlightBookingSystemException("Cannot delete customer with active bookings.");
        }
        customer.setDeleted(true);

        // SAVE AFTER DELETE
        try {
            FlightBookingSystemData.store(fbs);
            System.out.println("Customer hidden (deleted) and saved.");
        } catch (IOException ex) {
            throw new FlightBookingSystemException("Failed to save delete: " + ex.getMessage());
        }
    }

    @Override
    public void undo(FlightBookingSystem fbs) throws FlightBookingSystemException {
        // Optional
    }
}