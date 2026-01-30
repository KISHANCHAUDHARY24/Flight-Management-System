package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a flight in the booking system.
 */
public class Flight {
    private int id;
    private String flightNumber;
    private String origin;
    private String destination;
    private LocalDate departureDate;
    private final Set<Customer> passengers = new HashSet<>();
    private int capacity; // Added for 50-59%
    private double basePrice; // Added for 50-59%
    private boolean deleted = false; // Added for 70-79%

    /**
     * Constructor for Flight.
     * @param id Flight ID.
     * @param flightNumber Flight number.
     * @param origin Origin city.
     * @param destination Destination city.
     * @param departureDate Departure date.
     * @param capacity Max seats.
     * @param basePrice Base ticket price.
     */
    public Flight(int id, String flightNumber, String origin, String destination, LocalDate departureDate, int capacity, double basePrice) {
        this.id = id;
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.departureDate = departureDate;
        this.capacity = capacity;
        this.basePrice = basePrice;
    }

    // Getters and Setters...

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    /**
     * Adds a passenger if capacity allows.
     * @param passenger The customer.
     * @throws FlightBookingSystemException If full capacity.
     */
    public void addPassenger(Customer passenger) throws FlightBookingSystemException {
        if (passengers.size() >= capacity) {
            throw new FlightBookingSystemException("Flight at full capacity.");
        }
        passengers.add(passenger);
    }

    public void removePassenger(Customer passenger) {
        passengers.remove(passenger);
    }

    public List<Customer> getPassengers() {
        return new ArrayList<>(passengers);
    }

    /**
     * Calculates dynamic current price based on days left and fill ratio.
     * @param currentDate System date.
     * @return Dynamic price.
     */
    public double getCurrentPrice(LocalDate currentDate) {
        long days = ChronoUnit.DAYS.between(currentDate, departureDate);
        double multiplierDays = days < 7 ? 1.5 : days < 30 ? 1.2 : 1.0;
        double fillRatio = (double) passengers.size() / capacity;
        double multiplierFill = fillRatio > 0.8 ? 1.2 : fillRatio > 0.5 ? 1.1 : 1.0;
        return basePrice * multiplierDays * multiplierFill;
    }

    // toString methods...
    public String getDetailsShort() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/YYYY");
        return "Flight #" + id + " - " + flightNumber + " - " + origin + " to " + destination + " on " + departureDate.format(dtf);
    }

    public String getDetailsLong() {
        StringBuilder sb = new StringBuilder(getDetailsShort());
        sb.append("\nCapacity: ").append(capacity).append(", Base Price: $").append(basePrice);
        sb.append("\nPassengers:\n");
        if (passengers.isEmpty()) {
            sb.append("No passengers.\n");
        } else {
            for (Customer passenger : passengers) {
                sb.append(passenger.getName() + " (#" + passenger.getId() + ")\n");
            }
        }
        sb.append(passengers.size() + " passenger(s)\n");
        return sb.toString();
    }
}