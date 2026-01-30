package com;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;

public class MainFrame extends JFrame {
    private FlightManager manager = new FlightManager();

    public MainFrame() {
        setTitle("Flight Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        // Admin Panel
        AddFlightPanel addFlightPanel = new AddFlightPanel(manager);
        tabbedPane.addTab("Admin - Add Flight", addFlightPanel);

        ViewFlightsPanel viewFlightsPanel = new ViewFlightsPanel(manager);
        tabbedPane.addTab("View Flights", viewFlightsPanel);

        // User Panels
        SearchFlightPanel searchPanel = new SearchFlightPanel(manager);
        tabbedPane.addTab("Search Flights", searchPanel);

        BookFlightPanel bookPanel = new BookFlightPanel(manager);
        tabbedPane.addTab("Book Flight", bookPanel);

        ViewBookingsPanel viewBookingsPanel = new ViewBookingsPanel(manager);
        tabbedPane.addTab("View Bookings", viewBookingsPanel);

        CancelBookingPanel cancelPanel = new CancelBookingPanel(manager);
        tabbedPane.addTab("Cancel Booking", cancelPanel);

        add(tabbedPane);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
