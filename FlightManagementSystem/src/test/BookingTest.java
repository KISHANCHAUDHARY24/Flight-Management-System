package test;

import model.Booking;
import model.Customer;
import model.Flight;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for Booking.
 */
public class BookingTest {
    @Test
    public void testStatusAndFee() {
        Flight flight = new Flight(1, "AA101", "NY", "LA", LocalDate.now().plusDays(10), 100, 200.0);
        Customer customer = new Customer(1, "Test", "123", "email");
        Booking booking = new Booking(1, customer, flight, LocalDate.now(), 200.0);
        booking.setStatus(Booking.Status.CANCELLED);
        booking.setFee(20.0);
        assertEquals(Booking.Status.CANCELLED, booking.getStatus());
        assertEquals(20.0, booking.getFee(), 0.01);
    }
}