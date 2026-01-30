package commands;

import main.FlightBookingSystemException;
import model.FlightBookingSystem;

/**
 * Interface for all commands in the Flight Booking System.
 * Follows the Command design pattern to support execution and undo operations.
 * Every command must implement execute() and undo() methods.
 */
public interface Command {

    /**
     * The help / menu text displayed to the user in console mode.
     * Updated to include all available commands including the new ones.
     */
    String HELP_MESSAGE = 
        "Flight Booking System Menu:\n" +
        "1. List all flights\n" +
        "2. List all customers\n" +
        "3. Add a new flight\n" +
        "4. Add a new customer\n" +
        "5. Show flight details\n" +
        "6. Show customer details\n" +
        "7. Add a booking\n" +
        "8. Cancel a booking\n" +
        "9. Edit / Update a booking\n" +
        "10. Load GUI version\n" +
        "11. Help (show this menu)\n" +
        "12. Delete a flight (hide)\n" +
        "13. Delete a customer (hide)\n" +
        "0. Exit the program\n" +
        "\nEnter your choice (0-13): ";

    /**
     * Executes the command's main action.
     * 
     * @param flightBookingSystem the system instance to operate on
     * @throws FlightBookingSystemException if the operation cannot be completed
     *         (validation failure, business rule violation, etc.)
     */
    void execute(FlightBookingSystem flightBookingSystem) throws FlightBookingSystemException;

    /**
     * Reverses the effect of the execute() method.
     * Used mainly for rollback when saving to file fails.
     * Read-only commands (list, show, help) usually implement this as no-op.
     * 
     * @param flightBookingSystem the system instance to restore
     * @throws FlightBookingSystemException if the undo operation fails
     *         (very rare for most commands)
     */
    void undo(FlightBookingSystem flightBookingSystem) throws FlightBookingSystemException;
}