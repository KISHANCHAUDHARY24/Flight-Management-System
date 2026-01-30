package model;

import main.FlightBookingSystemException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Central class that manages the entire flight booking system.
 * Holds collections of flights and customers, generates booking IDs,
 * and enforces business rules.
 */
public class FlightBookingSystem {

    private final LocalDate systemDate = LocalDate.parse("2024-11-11");

    private final Map<Integer, Customer> customers = new TreeMap<>();
    private final Map<Integer, Flight> flights = new TreeMap<>();

    private int nextBookingId = 1;

    /**
     * Returns the fixed system date used for business logic
     * (e.g. determining past/future flights).
     */
    public LocalDate getSystemDate() {
        return systemDate;
    }

    /**
     * Returns only active (not deleted) and future flights.
     * Flights that have already departed or are marked as deleted are excluded.
     *
     * @return list of currently bookable flights
     */
    public List<Flight> getFlights() {
        List<Flight> activeFlights = new ArrayList<>();
        for (Flight f : flights.values()) {
            if (!f.isDeleted() && f.getDepartureDate().isAfter(systemDate)) {
                activeFlights.add(f);
            }
        }
        return activeFlights;
    }

    /**
     * Returns only customers that are not marked as deleted.
     *
     * @return list of active customers
     */
    public List<Customer> getCustomers() {
        List<Customer> activeCustomers = new ArrayList<>();
        for (Customer c : customers.values()) {
            if (!c.isDeleted()) {
                activeCustomers.add(c);
            }
        }
        return activeCustomers;
    }

    /**
     * Finds a flight by its ID.
     * Throws exception if flight doesn't exist or is marked as deleted.
     */
    public Flight getFlightByID(int id) throws FlightBookingSystemException {
        if (!flights.containsKey(id)) {
            throw new FlightBookingSystemException("No flight found with ID: " + id);
        }
        Flight f = flights.get(id);
        if (f.isDeleted()) {
            throw new FlightBookingSystemException("Flight with ID " + id + " has been deleted.");
        }
        return f;
    }

    /**
     * Finds a customer by their ID.
     * Throws exception if customer doesn't exist or is marked as deleted.
     */
    public Customer getCustomerByID(int id) throws FlightBookingSystemException {
        if (!customers.containsKey(id)) {
            throw new FlightBookingSystemException("No customer found with ID: " + id);
        }
        Customer c = customers.get(id);
        if (c.isDeleted()) {
            throw new FlightBookingSystemException("Customer with ID " + id + " has been deleted.");
        }
        return c;
    }

    /**
     * Adds a new flight to the system after performing validation checks.
     *
     * @param flight the flight object to add
     * @throws FlightBookingSystemException if validation fails
     */
    public void addFlight(Flight flight) throws FlightBookingSystemException {
        if (flight == null) {
            throw new FlightBookingSystemException("Cannot add null flight.");
        }

        // 1. Check for duplicate ID
        if (flights.containsKey(flight.getId())) {
            throw new FlightBookingSystemException("Flight with ID " + flight.getId() + " already exists.");
        }

        // 2. Check for duplicate flight number + same departure date
        for (Flight existing : flights.values()) {
            if (existing.getFlightNumber().equalsIgnoreCase(flight.getFlightNumber()) &&
                existing.getDepartureDate().isEqual(flight.getDepartureDate()) &&
                !existing.isDeleted()) {
                throw new FlightBookingSystemException(
                        "A flight with number " + flight.getFlightNumber() +
                        " already departs on " + flight.getDepartureDate() + ".");
            }
        }

        // 3. Optional: prevent adding past flights
        if (flight.getDepartureDate().isBefore(systemDate) ||
            flight.getDepartureDate().isEqual(systemDate)) {
            throw new FlightBookingSystemException(
                    "Cannot add a flight with departure date in the past or today.");
        }

        // 4. Basic sanity checks
        if (flight.getCapacity() <= 0) {
            throw new FlightBookingSystemException("Flight capacity must be positive.");
        }
        if (flight.getBasePrice() < 0) {
            throw new FlightBookingSystemException("Base price cannot be negative.");
        }

        // All checks passed → add the flight
        flights.put(flight.getId(), flight);
    }

    /**
     * Adds a new customer to the system after performing validation checks.
     *
     * @param customer the customer object to add
     * @throws FlightBookingSystemException if validation fails
     */
    public void addCustomer(Customer customer) throws FlightBookingSystemException {
        if (customer == null) {
            throw new FlightBookingSystemException("Cannot add null customer.");
        }

        // 1. Check for duplicate ID
        if (customers.containsKey(customer.getId())) {
            throw new FlightBookingSystemException("Customer with ID " + customer.getId() + " already exists.");
        }

        // 2. Basic field validation
        if (customer.getName() == null || customer.getName().trim().isEmpty()) {
            throw new FlightBookingSystemException("Customer name cannot be empty.");
        }
        if (customer.getPhone() == null || customer.getPhone().trim().isEmpty()) {
            throw new FlightBookingSystemException("Phone number cannot be empty.");
        }
        if (customer.getEmail() == null || customer.getEmail().trim().isEmpty()) {
            throw new FlightBookingSystemException("Email cannot be empty.");
        }

        // Optional: very basic email format check (can be improved)
        if (!customer.getEmail().contains("@") || !customer.getEmail().contains(".")) {
            throw new FlightBookingSystemException("Invalid email format.");
        }

        // All checks passed → add the customer
        customers.put(customer.getId(), customer);
    }

    /**
     * Returns the next available booking ID and increments the counter.
     */
    public int getNextBookingId() {
        return nextBookingId++;
    }

    /**
     * Manually sets the next booking ID (mainly used during data loading).
     */
    public void setNextBookingId(int nextBookingId) {
        if (nextBookingId < 1) {
            throw new IllegalArgumentException("Next booking ID must be at least 1");
        }
        this.nextBookingId = nextBookingId;
    }

    // Optional: helper method to get ALL flights (including deleted/past) - useful for admin/reports
    public List<Flight> getAllFlightsIncludingDeleted() {
        return new ArrayList<>(flights.values());
    }

    // Optional: helper method to get ALL customers (including deleted)
    public List<Customer> getAllCustomersIncludingDeleted() {
        return new ArrayList<>(customers.values());
    }
}