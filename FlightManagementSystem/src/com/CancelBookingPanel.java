package com;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CancelBookingPanel extends JPanel {
    private FlightManager manager;
    private JTextField bookingIdField;

    public CancelBookingPanel(FlightManager manager) {
        this.manager = manager;
        setLayout(new GridLayout(2, 2));

        add(new JLabel("Booking ID:"));
        bookingIdField = new JTextField();
        add(bookingIdField);

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String bookingId = bookingIdField.getText();
                try {
                    manager.cancelBooking(bookingId);
                    JOptionPane.showMessageDialog(null, "Booking canceled successfully!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });
        add(cancelButton);
    }
}
