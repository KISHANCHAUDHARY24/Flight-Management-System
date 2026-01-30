package data;

import main.FlightBookingSystemException;
import model.Booking;
import model.Customer;
import model.Flight;
import model.FlightBookingSystem;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * Manages booking data storage.
 */
public class BookingDataManager implements DataManager {

    private final String RESOURCE = "./resources/data/bookings.txt";

    @Override
    public void loadData(FlightBookingSystem fbs) throws IOException, FlightBookingSystemException {
        File file = new File(RESOURCE);
        if (!file.exists()) {
            System.out.println("[INFO] bookings.txt not found - starting with empty bookings");
            return;
        }

        System.out.println("[DEBUG] Loading bookings from: " + file.getAbsolutePath());

        int maxId = 0;
        int loaded = 0;
        int problems = 0;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] properties = line.split(SEPARATOR, -1);
                try {
                    if (properties.length < 6) {
                        System.out.println("[WARN] Skipping invalid booking line: too few fields → " + line);
                        problems++;
                        continue;
                    }

                    int id = Integer.parseInt(properties[0].trim());
                    int customerId = Integer.parseInt(properties[1].trim());
                    int flightId = Integer.parseInt(properties[2].trim());
                    LocalDate bookingDate = LocalDate.parse(properties[3].trim());
                    Booking.Status status = Booking.Status.valueOf(properties[4].trim());
                    double price = Double.parseDouble(properties[5].trim());

                    double fee = (properties.length >= 7) ? Double.parseDouble(properties[6].trim()) : 0.0;

                    Customer customer = fbs.getCustomerByID(customerId);
                    Flight flight = fbs.getFlightByID(flightId);

                    Booking booking = new Booking(id, customer, flight, bookingDate, price);
                    booking.setStatus(status);
                    booking.setFee(fee);

                    customer.addBooking(booking);

                    if (status == Booking.Status.ACTIVE) {
                        try {
                            flight.addPassenger(customer);
                            System.out.println("[DEBUG] Seat reserved for booking #" + id + 
                                               " on flight " + flightId);
                        } catch (FlightBookingSystemException ex) {
                            System.out.println("[WARN] Could not reserve seat for booking #" + id + 
                                               " on flight " + flightId + ": " + ex.getMessage());
                            // Continue loading - do not crash the entire load
                        }
                    }

                    maxId = Math.max(maxId, id);
                    loaded++;
                } catch (Exception ex) {
                    System.out.println("[WARN] Skipping bad booking line: " + ex.getMessage() + " → " + line);
                    problems++;
                }
            }
        }

        fbs.setNextBookingId(maxId + 1);
        System.out.println("[SUMMARY] Loaded " + loaded + " bookings | Problems/skipped: " + problems);
    }

    @Override
    public void storeData(FlightBookingSystem fbs) throws IOException {
        System.out.println("[DEBUG] Saving bookings to: " + RESOURCE);

        try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
            int count = 0;
            for (Customer customer : fbs.getAllCustomersIncludingDeleted()) {
                for (Booking booking : customer.getBookings()) {
                    out.print(booking.getId() + SEPARATOR);
                    out.print(customer.getId() + SEPARATOR);
                    out.print(booking.getFlight().getId() + SEPARATOR);
                    out.print(booking.getBookingDate() + SEPARATOR);
                    out.print(booking.getStatus() + SEPARATOR);
                    out.print(booking.getPrice() + SEPARATOR);
                    out.print(booking.getFee() + SEPARATOR);
                    out.println();
                    count++;
                }
            }
            System.out.println("[SUCCESS] Bookings saved. Total: " + count);
        } catch (IOException ex) {
            System.out.println("[ERROR] Failed to save bookings: " + ex.getMessage());
            ex.printStackTrace();
            throw ex;
        }
    }
}