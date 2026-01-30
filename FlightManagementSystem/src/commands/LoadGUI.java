package commands;

import gui.MainWindow;
import main.FlightBookingSystemException;
import model.FlightBookingSystem;

/**
 * Loads GUI.
 */
public class LoadGUI implements Command {
    @Override
    public void execute(FlightBookingSystem fbs) throws FlightBookingSystemException {
        new MainWindow(fbs);
    }

    @Override
    public void undo(FlightBookingSystem fbs) {
        // No op
    }
}