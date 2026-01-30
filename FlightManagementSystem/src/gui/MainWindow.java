package gui;

import commands.*;
import data.FlightBookingSystemData;
import main.FlightBookingSystemException;
import model.Booking;
import model.Customer;
import model.Flight;
import model.FlightBookingSystem;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;

/**
 * Main GUI window for the Flight Booking Management System.
 * Provides menu-based access to view, add, delete and manage flights, customers and bookings.
 */
public class MainWindow extends JFrame implements ActionListener {
    private JMenuBar menuBar;
    private JMenu adminMenu, flightsMenu, bookingsMenu, customersMenu;
    private JMenuItem adminExit, flightsView, flightsAdd, flightsDel, flightsViewPassengers;
    private JMenuItem bookingsIssue, bookingsUpdate, bookingsCancel;
    private JMenuItem custView, custAdd, custDel, custViewBookings;
    private FlightBookingSystem fbs;

    public MainWindow(FlightBookingSystem fbs) {
        this.fbs = fbs;
        initialize();
    }

    public FlightBookingSystem getFlightBookingSystem() {
        return fbs;
    }

    private void initialize() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            // silently ignore look-and-feel errors - use default
        }

        setTitle("Flight Booking Management System");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center on screen

        // Menu bar setup
        menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        // Admin menu
        adminMenu = new JMenu("Admin");
        menuBar.add(adminMenu);
        adminExit = new JMenuItem("Exit");
        adminMenu.add(adminExit);
        adminExit.addActionListener(this);

        // Flights menu
        flightsMenu = new JMenu("Flights");
        menuBar.add(flightsMenu);
        flightsView = new JMenuItem("View");
        flightsAdd = new JMenuItem("Add");
        flightsDel = new JMenuItem("Delete");
        flightsViewPassengers = new JMenuItem("View Passengers");
        flightsMenu.add(flightsView);
        flightsMenu.add(flightsAdd);
        flightsMenu.add(flightsDel);
        flightsMenu.add(flightsViewPassengers);
        flightsView.addActionListener(this);
        flightsAdd.addActionListener(this);
        flightsDel.addActionListener(this);
        flightsViewPassengers.addActionListener(this);

        // Bookings menu
        bookingsMenu = new JMenu("Bookings");
        menuBar.add(bookingsMenu);
        bookingsIssue = new JMenuItem("Issue");
        bookingsUpdate = new JMenuItem("Update");
        bookingsCancel = new JMenuItem("Cancel");
        bookingsMenu.add(bookingsIssue);
        bookingsMenu.add(bookingsUpdate);
        bookingsMenu.add(bookingsCancel);
        bookingsIssue.addActionListener(this);
        bookingsUpdate.addActionListener(this);
        bookingsCancel.addActionListener(this);

        // Customers menu
        customersMenu = new JMenu("Customers");
        menuBar.add(customersMenu);
        custView = new JMenuItem("View");
        custAdd = new JMenuItem("Add");
        custDel = new JMenuItem("Delete");
        custViewBookings = new JMenuItem("View Bookings");
        customersMenu.add(custView);
        customersMenu.add(custAdd);
        customersMenu.add(custDel);
        customersMenu.add(custViewBookings);
        custView.addActionListener(this);
        custAdd.addActionListener(this);
        custDel.addActionListener(this);
        custViewBookings.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == adminExit) {
            try {
                FlightBookingSystemData.store(fbs);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Error saving data: " + ex.getMessage(),
                        "Save Error",
                        JOptionPane.ERROR_MESSAGE);
            }
            System.exit(0);
        }
        else if (ae.getSource() == flightsView) {
            displayFlights();
        }
        else if (ae.getSource() == flightsAdd) {
            new AddFlightWindow(this);
        }
        else if (ae.getSource() == flightsDel) {
            deleteFlight();
        }
        else if (ae.getSource() == flightsViewPassengers) {
            viewFlightPassengers();
        }
        else if (ae.getSource() == bookingsIssue) {
            new AddBookingWindow(this);
        }
        else if (ae.getSource() == bookingsUpdate) {
            new UpdateBookingWindow(this);
        }
        else if (ae.getSource() == bookingsCancel) {
            new CancelBookingWindow(this);
        }
        else if (ae.getSource() == custView) {
            displayCustomers();
        }
        else if (ae.getSource() == custAdd) {
            new AddCustomerWindow(this);
        }
        else if (ae.getSource() == custDel) {
            deleteCustomer();
        }
        else if (ae.getSource() == custViewBookings) {
            viewCustomerBookings();
        }
    }

    public void displayFlights() {
        List<Flight> flightsList = fbs.getFlights();
        String[] columns = {"ID", "Flight No", "Origin", "Destination", "Departure Date", "Capacity", "Available", "Current Price"};
        Object[][] data = new Object[flightsList.size()][8];

        for (int i = 0; i < flightsList.size(); i++) {
            Flight flight = flightsList.get(i);
            data[i][0] = flight.getId();
            data[i][1] = flight.getFlightNumber();
            data[i][2] = flight.getOrigin();
            data[i][3] = flight.getDestination();
            data[i][4] = flight.getDepartureDate();
            data[i][5] = flight.getCapacity();
            data[i][6] = flight.getCapacity() - flight.getPassengers().size();
            data[i][7] = String.format("%.2f", flight.getCurrentPrice(fbs.getSystemDate()));
        }

        JTable table = new JTable(data, columns);
        table.setAutoCreateRowSorter(true); // allow sorting by clicking headers

        getContentPane().removeAll();
        getContentPane().add(new JScrollPane(table));
        revalidate();
        repaint();
    }

    public void displayCustomers() {
        List<Customer> customersList = fbs.getCustomers();
        String[] columns = {"ID", "Name", "Phone", "Email", "Bookings Count"};
        Object[][] data = new Object[customersList.size()][5];

        for (int i = 0; i < customersList.size(); i++) {
            Customer customer = customersList.get(i);
            data[i][0] = customer.getId();
            data[i][1] = customer.getName();
            data[i][2] = customer.getPhone();
            data[i][3] = customer.getEmail();
            data[i][4] = customer.getBookings().size();
        }

        JTable table = new JTable(data, columns);
        table.setAutoCreateRowSorter(true);

        getContentPane().removeAll();
        getContentPane().add(new JScrollPane(table));
        revalidate();
        repaint();
    }

    private void deleteFlight() {
        String idStr = JOptionPane.showInputDialog(this, "Enter Flight ID to delete:");
        if (idStr == null || idStr.trim().isEmpty()) return;

        int confirm = JOptionPane.showConfirmDialog(this,
                "Really delete flight ID " + idStr + "?\nThis cannot be undone easily.",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(idStr.trim());
                Command cmd = new DeleteFlight(id);
                cmd.execute(fbs);
                JOptionPane.showMessageDialog(this, "Flight deleted (hidden).", "Success", JOptionPane.INFORMATION_MESSAGE);
                displayFlights();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID format.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (FlightBookingSystemException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteCustomer() {
        String idStr = JOptionPane.showInputDialog(this, "Enter Customer ID to delete:");
        if (idStr == null || idStr.trim().isEmpty()) return;

        int confirm = JOptionPane.showConfirmDialog(this,
                "Really delete customer ID " + idStr + "?\nThis cannot be undone easily.",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(idStr.trim());
                Command cmd = new DeleteCustomer(id);
                cmd.execute(fbs);
                JOptionPane.showMessageDialog(this, "Customer deleted (hidden).", "Success", JOptionPane.INFORMATION_MESSAGE);
                displayCustomers();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID format.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (FlightBookingSystemException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void viewFlightPassengers() {
        String idStr = JOptionPane.showInputDialog(this, "Enter Flight ID:");
        if (idStr == null || idStr.trim().isEmpty()) return;

        try {
            int id = Integer.parseInt(idStr.trim());
            Flight flight = fbs.getFlightByID(id);
            List<Customer> passengers = flight.getPassengers();

            String[] columns = {"ID", "Name", "Phone", "Email"};
            Object[][] data = new Object[passengers.size()][4];

            for (int i = 0; i < passengers.size(); i++) {
                Customer c = passengers.get(i);
                data[i][0] = c.getId();
                data[i][1] = c.getName();
                data[i][2] = c.getPhone();
                data[i][3] = c.getEmail();
            }

            JTable table = new JTable(data, columns);
            table.setAutoCreateRowSorter(true);

            JFrame popup = new JFrame("Passengers for Flight #" + id);
            popup.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            popup.add(new JScrollPane(table));
            popup.setSize(600, 400);
            popup.setLocationRelativeTo(this);
            popup.setVisible(true);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID format.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (FlightBookingSystemException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewCustomerBookings() {
        String idStr = JOptionPane.showInputDialog(this, "Enter Customer ID:");
        if (idStr == null || idStr.trim().isEmpty()) return;

        try {
            int id = Integer.parseInt(idStr.trim());
            Customer customer = fbs.getCustomerByID(id);
            List<Booking> bookings = customer.getBookings();

            String[] columns = {"Booking ID", "Flight ID", "Date", "Price", "Fee", "Status"};
            Object[][] data = new Object[bookings.size()][6];

            for (int i = 0; i < bookings.size(); i++) {
                Booking b = bookings.get(i);
                data[i][0] = b.getId();
                data[i][1] = b.getFlight().getId();
                data[i][2] = b.getBookingDate();
                data[i][3] = String.format("%.2f", b.getPrice());
                data[i][4] = String.format("%.2f", b.getFee());
                data[i][5] = b.getStatus();
            }

            JTable table = new JTable(data, columns);
            table.setAutoCreateRowSorter(true);

            JFrame popup = new JFrame("Bookings for Customer #" + id);
            popup.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            popup.add(new JScrollPane(table));
            popup.setSize(700, 400);
            popup.setLocationRelativeTo(this);
            popup.setVisible(true);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID format.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (FlightBookingSystemException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}