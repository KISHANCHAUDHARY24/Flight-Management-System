package com;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class ViewBookingsPanel extends JPanel {
    private FlightManager manager;
    private JTable table;

    public ViewBookingsPanel(FlightManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout());

        String[] columns = {"Booking ID", "Flight ID", "Passenger Name", "Date"};
        updateTable(columns);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> updateTable(columns));
        add(refreshButton, BorderLayout.SOUTH);
    }

    private void updateTable(String[] columns) {
        if (table != null) remove(new JScrollPane(table));

        List<Booking> bookings = manager.getAllBookings();
        Object[][] data = new Object[bookings.size()][4];
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");

        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            data[i][0] = b.getBookingId();
            data[i][1] = b.getFlight().getFlightId();
            data[i][2] = b.getPassenger().getName();
            data[i][3] = sdf.format(b.getBookingDate());
        }

        table = new JTable(data, columns);
        add(new JScrollPane(table), BorderLayout.CENTER);
        revalidate();
        repaint();
    }
}