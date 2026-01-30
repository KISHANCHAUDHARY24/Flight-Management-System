package com;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BookFlightPanel extends JPanel {
    private FlightManager manager;
    private JTextField flightIdField, nameField;

    public BookFlightPanel(FlightManager manager) {
        this.manager = manager;
        setLayout(new GridLayout(3, 2));

        add(new JLabel("Flight ID:"));
        flightIdField = new JTextField();
        add(flightIdField);

        add(new JLabel("Passenger Name:"));
        nameField = new JTextField();
        add(nameField);

        JButton bookButton = new JButton("Book");
        bookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String flightId = flightIdField.getText();
                String name = nameField.getText();
                Flight flight = null;
                for (Flight f : manager.getAllFlights()) {
                    if (f.getFlightId().equals(flightId)) {
                        flight = f;
                        break;
                    }
                }
                if (flight != null) {
                    try {
                        Booking booking = manager.bookFlight(flight, name);
                        JOptionPane.showMessageDialog(null, "Booking successful! ID: " + booking.getBookingId());
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Flight not found!");
                }
            }
        });
        add(bookButton);
    }
}
