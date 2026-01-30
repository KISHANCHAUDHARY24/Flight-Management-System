package main;

/**
 * Custom exception for the Flight Booking System.
 */
public class FlightBookingSystemException extends Exception {

    // This silences the serializable warning - safe and standard
    private static final long serialVersionUID = 1L;

    public FlightBookingSystemException(String message) {
        super(message);
    }

    // Optional: constructor with cause (good practice)
    public FlightBookingSystemException(String message, Throwable cause) {
        super(message, cause);
    }
}