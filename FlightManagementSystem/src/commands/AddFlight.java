package commands;

import data.FlightBookingSystemData;
import main.FlightBookingSystemException;
import model.Flight;
import model.FlightBookingSystem;
import java.time.LocalDate;
import java.io.IOException;

public class AddFlight implements Command {
    private final String flightNumber;
    private final String origin;
    private final String destination;
    private final LocalDate departureDate;
    private final int capacity;
    private final double basePrice;

    public AddFlight(String flightNumber, String origin, String destination,
                     LocalDate departureDate, int capacity, double basePrice) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.departureDate = departureDate;
        this.capacity = capacity;
        this.basePrice = basePrice;
    }

    @Override
    public void execute(FlightBookingSystem fbs) throws FlightBookingSystemException {
        System.out.println("[DEBUG AddFlight] Starting to add flight: " + flightNumber);

        int maxId = 0;
        for (Flight f : fbs.getAllFlightsIncludingDeleted()) {
            maxId = Math.max(maxId, f.getId());
        }
        Flight flight = new Flight(++maxId, flightNumber, origin, destination,
                                  departureDate, capacity, basePrice);
        fbs.addFlight(flight);

        System.out.println("[DEBUG AddFlight] Flight created ID " + flight.getId() + " - now saving...");

        // SAVE AFTER ADDING + debug
        try {
            FlightBookingSystemData.store(fbs);
            System.out.println("[SUCCESS AddFlight] Flight " + flightNumber + " (ID " + flight.getId() + ") added and saved.");
        } catch (IOException ex) {
            System.out.println("[ERROR AddFlight] Failed to save flight: " + ex.getMessage());
            ex.printStackTrace();
            throw new FlightBookingSystemException("Failed to save flight: " + ex.getMessage());
        }
    }

    @Override
    public void undo(FlightBookingSystem fbs) throws FlightBookingSystemException {
        System.out.println("[DEBUG AddFlight] Undo called (not fully implemented)");
    }
}