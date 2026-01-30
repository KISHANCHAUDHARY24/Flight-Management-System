package data;

import main.FlightBookingSystemException;
import model.Customer;
import model.FlightBookingSystem;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Manages customer data storage.
 */
public class CustomerDataManager implements DataManager {

    private final String RESOURCE = "./resources/data/customers.txt";

    @Override
    public void loadData(FlightBookingSystem fbs) throws IOException, FlightBookingSystemException {
        File file = new File(RESOURCE);
        if (!file.exists()) {
            System.out.println("[INFO CustomerDataManager] File not found: " + RESOURCE + 
                               " - starting with empty customers");
            return;
        }

        System.out.println("[DEBUG CustomerDataManager] Loading customers from: " + file.getAbsolutePath());

        int loadedCount = 0;
        int skippedCount = 0;

        try (Scanner sc = new Scanner(file)) {
            int line_idx = 1;
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] properties = line.split(SEPARATOR, -1);
                try {
                    if (properties.length < 3) {  // Minimum: ID, name, phone
                        System.out.println("[WARN] Skipping invalid line " + line_idx + 
                                           ": too few fields (need at least ID::name::phone) → " + line);
                        skippedCount++;
                        line_idx++;
                        continue;
                    }

                    int id = Integer.parseInt(properties[0].trim());
                    String name = properties[1].trim();
                    String phone = properties[2].trim();

                    // Email is optional - default to empty string
                    String email = (properties.length >= 4) ? properties[3].trim() : "";

                    // Deleted flag is optional - default to false
                    boolean deleted = (properties.length >= 5) && Boolean.parseBoolean(properties[4].trim());

                    if (name.isEmpty()) {
                        System.out.println("[WARN] Skipping line " + line_idx + ": name is empty → " + line);
                        skippedCount++;
                        line_idx++;
                        continue;
                    }

                    Customer customer = new Customer(id, name, phone, email);
                    customer.setDeleted(deleted);

                    fbs.addCustomer(customer);
                    loadedCount++;

                    System.out.println("[DEBUG] Loaded customer → ID: " + id +
                                       ", Name: " + name +
                                       ", Phone: " + phone +
                                       ", Email: " + (email.isEmpty() ? "(empty)" : email) +
                                       ", Deleted: " + deleted);
                } catch (NumberFormatException nfe) {
                    System.out.println("[WARN] Skipping line " + line_idx + 
                                       ": invalid number format (ID) → " + line);
                    skippedCount++;
                } catch (Exception ex) {
                    System.out.println("[WARN] Skipping line " + line_idx + 
                                       ": " + ex.getMessage() + " → " + line);
                    skippedCount++;
                }
                line_idx++;
            }
        }

        System.out.println("[SUMMARY CustomerDataManager] Loaded successfully: " + loadedCount + 
                           " customers | Skipped invalid lines: " + skippedCount);
    }

    @Override
    public void storeData(FlightBookingSystem fbs) throws IOException {
        System.out.println("[DEBUG CustomerDataManager] Saving customers to: " + RESOURCE);

        try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
            for (Customer customer : fbs.getAllCustomersIncludingDeleted()) {
                out.print(customer.getId() + SEPARATOR);
                out.print(customer.getName() + SEPARATOR);
                out.print(customer.getPhone() + SEPARATOR);
                out.print(customer.getEmail() + SEPARATOR);
                out.print(customer.isDeleted() + SEPARATOR);
                out.println();
            }
            System.out.println("[SUCCESS CustomerDataManager] Customers saved successfully. " +
                               "Total saved: " + fbs.getAllCustomersIncludingDeleted().size());
        } catch (IOException ex) {
            System.out.println("[ERROR CustomerDataManager] Failed to save customers file: " + ex.getMessage());
            ex.printStackTrace();
            throw ex;
        }
    }
}