package com;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class ViewFlightsPanel extends JPanel {
    private FlightManager manager;
    private JTable table;

    public ViewFlightsPanel(FlightManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Origin", "Destination", "Date", "Available Seats"};
        updateTable(columns);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> updateTable(columns));
        add(refreshButton, BorderLayout.SOUTH);
    }

    private void updateTable(String[] columns) {
        if (table != null) remove(new JScrollPane(table));  // Refresh

        List<Flight> flights = manager.getAllFlights();
        Object[][] data = new Object[flights.size()][5];
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        for (int i = 0; i < flights.size(); i++) {
            Flight f = flights.get(i);
            data[i][0] = f.getFlightId();
            data[i][1] = f.getOrigin();
            data[i][2] = f.getDestination();
            data[i][3] = sdf.format(f.getDepartureDate());
            data[i][4] = f.getAvailableSeats();
        }

        table = new JTable(data, columns);
        add(new JScrollPane(table), BorderLayout.CENTER);
        revalidate();
        repaint();
    }
}