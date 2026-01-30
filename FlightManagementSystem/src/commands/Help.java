package commands;

import model.FlightBookingSystem;

/**
 * Shows help.
 */
public class Help implements Command {
    @Override
    public void execute(FlightBookingSystem fbs) {
        System.out.println(HELP_MESSAGE);
    }

    @Override
    public void undo(FlightBookingSystem fbs) {
        // No op
    }
}