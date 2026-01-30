package commands;

import data.FlightBookingSystemData;
import main.FlightBookingSystemException;
import model.Customer;
import model.FlightBookingSystem;

import java.io.IOException;

public class AddCustomer implements Command {
    private final String name;
    private final String phone;
    private final String email;

    public AddCustomer(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    @Override
    public void execute(FlightBookingSystem fbs) throws FlightBookingSystemException {
        System.out.println("[DEBUG AddCustomer] Starting to add customer: " + name);

        int maxId = 0;
        for (Customer c : fbs.getAllCustomersIncludingDeleted()) {
            maxId = Math.max(maxId, c.getId());
        }
        Customer customer = new Customer(++maxId, name, phone, email);
        fbs.addCustomer(customer);

        System.out.println("[DEBUG AddCustomer] Customer created ID " + customer.getId() + " - now saving...");

        // SAVE AFTER ADDING + debug
        try {
            FlightBookingSystemData.store(fbs);
            System.out.println("[SUCCESS AddCustomer] Customer " + name + " (ID " + customer.getId() + ") added and saved.");
        } catch (IOException ex) {
            System.out.println("[ERROR AddCustomer] Failed to save customer: " + ex.getMessage());
            ex.printStackTrace();
            throw new FlightBookingSystemException("Failed to save customer: " + ex.getMessage());
        }
    }

    @Override
    public void undo(FlightBookingSystem fbs) throws FlightBookingSystemException {
        System.out.println("[DEBUG AddCustomer] Undo called (not fully implemented)");
    }
}