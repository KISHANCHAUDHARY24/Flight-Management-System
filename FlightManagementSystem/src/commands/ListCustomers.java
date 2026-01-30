package commands;

import model.Customer;
import model.FlightBookingSystem;
import java.util.List;

/**
 * Lists customers.
 */
public class ListCustomers implements Command {
    @Override
    public void execute(FlightBookingSystem fbs) {
        List<Customer> customers = fbs.getCustomers();
        for (Customer customer : customers) {
            System.out.println("Customer #" + customer.getId() + " " + customer.getName() + " - Phone: " + customer.getPhone() + " - Email: " + customer.getEmail() + " - Bookings: " + customer.getBookings().size());
        }
        System.out.println(customers.size() + " customer(s)");
    }

    @Override
    public void undo(FlightBookingSystem fbs) {
        // No op
    }
}