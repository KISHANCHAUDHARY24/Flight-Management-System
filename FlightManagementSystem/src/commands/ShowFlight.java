package commands;

import main.FlightBookingSystemException;
import model.Flight;
import model.FlightBookingSystem;

/**
 * Shows flight details.
 */
public class ShowFlight implements Command {
    private final int flightId;

    public ShowFlight(int flightId) {
        this.flightId = flightId;
    }

    @Override
    public void execute(FlightBookingSystem fbs) throws FlightBookingSystemException {
        Flight flight = fbs.getFlightByID(flightId);
        System.out.println(flight.getDetailsLong() + " - Current Price: $" + flight.getCurrentPrice(fbs.getSystemDate()));
    }

    @Override
    public void undo(FlightBookingSystem fbs) {
        // No op
    }
}