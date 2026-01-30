package data;

import main.FlightBookingSystemException;
import model.FlightBookingSystem;
import java.io.IOException;

/**
 * Interface for data managers.
 */
public interface DataManager {
    String SEPARATOR = "::";

    void loadData(FlightBookingSystem fbs) throws IOException, FlightBookingSystemException;
    void storeData(FlightBookingSystem fbs) throws IOException;
}