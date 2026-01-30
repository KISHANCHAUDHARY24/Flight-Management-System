package test;

import model.Flight;
import org.junit.Test;
import java.time.LocalDate;
import static org.junit.Assert.*;

/**
 * Unit tests for Flight.
 */
public class FlightTest {
    @Test
    public void testDynamicPrice() {
        Flight flight = new Flight(1, "AA101", "NY", "LA", LocalDate.parse("2024-11-20"), 100, 200.0);
        double price = flight.getCurrentPrice(LocalDate.parse("2024-11-11")); // 9 days left
        assertEquals(240.0, price, 0.01); // 1.2 * 200 (days <30), fill=0 ->1.0
    }

    @Test
    public void testCapacity() {
        Flight flight = new Flight(1, "AA101", "NY", "LA", LocalDate.now().plusDays(10), 2, 200.0);
        Customer c1 = new Customer(1, "Test", "123", "test@email.com");
        Customer c2 = new Customer(2, "Test2", "456", "test2@email.com");
        Customer c3 = new Customer(3, "Test3", "789", "test3@email.com");
        flight.addPassenger(c1);
        flight.addPassenger(c2);
        try {
            flight.addPassenger(c3);
            fail("Should throw exception");
        } catch (Exception e) {
            assertTrue(e.getMessage().contains("full capacity"));
        }
    }
}