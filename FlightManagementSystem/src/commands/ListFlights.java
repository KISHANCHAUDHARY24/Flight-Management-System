package commands;

import model.Flight;
import model.FlightBookingSystem;
import java.util.List;

/**
 * Lists flights.
 */
public class ListFlights implements Command {
    @Override
    public void execute(FlightBookingSystem fbs) {
        List<Flight> flights = fbs.getFlights();
        for (Flight flight : flights) {
            System.out.println(flight.getDetailsShort() + " - Current Price: $" + flight.getCurrentPrice(fbs.getSystemDate()));
        }
        System.out.println(flights.size() + " flight(s)");
    }

    @Override
    public void undo(FlightBookingSystem fbs) {
        // No op
    }
}