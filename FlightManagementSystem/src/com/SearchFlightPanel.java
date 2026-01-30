package com;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.List;

public class SearchFlightPanel extends JPanel {
    private FlightManager manager;
    private JTextField originField, destField;
    private JTable table;

    public SearchFlightPanel(FlightManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(2, 2));
        formPanel.add(new JLabel("Origin:"));
        originField = new JTextField();
        formPanel.add(originField);

        formPanel.add(new JLabel("Destination:"));
        destField = new JTextField();
        formPanel.add(destField);

        add(formPanel, BorderLayout.NORTH);

        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateTable();
            }
        });
        add(searchButton, BorderLayout.SOUTH);
    }

    private void updateTable() {
        if (table != null) remove(new JScrollPane(table));

        String origin = originField.getText();
        String dest = destField.getText();
        List<Flight> results = manager.searchFlights(origin, dest);

        String[] columns = {"ID", "Origin", "Destination", "Date", "Available Seats"};
        Object[][] data = new Object[results.size()][5];
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        for (int i = 0; i < results.size(); i++) {
            Flight f = results.get(i);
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
