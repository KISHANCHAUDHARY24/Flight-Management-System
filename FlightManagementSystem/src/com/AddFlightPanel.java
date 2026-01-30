package com;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class AddFlightPanel extends JPanel {
    private FlightManager manager;
    private JTextField originField, destField, dateField, seatsField;

    public AddFlightPanel(FlightManager manager) {
        this.manager = manager;
        setLayout(new GridLayout(5, 2));

        add(new JLabel("Origin:"));
        originField = new JTextField();
        add(originField);

        add(new JLabel("Destination:"));
        destField = new JTextField();
        add(destField);

        add(new JLabel("Departure Date (yyyy-MM-dd):"));
        dateField = new JTextField();
        add(dateField);

        add(new JLabel("Total Seats:"));
        seatsField = new JTextField();
        add(seatsField);

        JButton addButton = new JButton("Add Flight");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String origin = originField.getText();
                    String dest = destField.getText();
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    java.util.Date date = sdf.parse(dateField.getText());
                    int seats = Integer.parseInt(seatsField.getText());
                    manager.addFlight(origin, dest, date, seats);
                    JOptionPane.showMessageDialog(null, "Flight added successfully!");
                } catch (ParseException | NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid input: " + ex.getMessage());
                }
            }
        });
        add(addButton);
    }
}