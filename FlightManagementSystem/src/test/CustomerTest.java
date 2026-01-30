package test;

import model.Customer;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for Customer.
 */
public class CustomerTest {
    @Test
    public void testEmail() {
        Customer customer = new Customer(1, "Test", "123", "test@email.com");
        assertEquals("test@email.com", customer.getEmail());
    }

    @Test
    public void testDeleted() {
        Customer customer = new Customer(1, "Test", "123", "email");
        customer.setDeleted(true);
        assertTrue(customer.isDeleted());
    }
}