package commands;

import data.FlightBookingSystemData;
import main.FlightBookingSystemException;
import model.Flight;
import model.FlightBookingSystem;

public class DeleteFlight implements Command {
    private final int flightId;

    public DeleteFlight(int flightId) {
        this.flightId = flightId;
    }

    @Override
    public void execute(FlightBookingSystem fbs) throws FlightBookingSystemException {
        Flight flight = fbs.getFlightByID(flightId);
        if (!flight.getPassengers().isEmpty()) {
            throw new FlightBookingSystemException("Cannot delete flight with passengers.");
        }
        flight.setDeleted(true);

        // SAVE AFTER DELETE
        try {
            FlightBookingSystemData.store(fbs);
            System.out.println("Flight hidden (deleted) and saved.");
        } catch (IOException ex) {
            throw new FlightBookingSystemException("Failed to save delete: " + ex.getMessage());
        }
    }

    @Override
    public void undo(FlightBookingSystem fbs) throws FlightBookingSystemException {
        // Optional: setDeleted(false)
    }
}