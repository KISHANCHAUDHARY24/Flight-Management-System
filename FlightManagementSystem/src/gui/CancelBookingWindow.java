package gui;

import commands.CancelBooking;
import commands.Command;
import main.FlightBookingSystemException;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 * Window to cancel booking.
 */
public class CancelBookingWindow extends JFrame implements ActionListener {
    private MainWindow mw;
    private JTextField custIdText = new JTextField();
    private JTextField flightIdText = new JTextField();
    private JButton cancelBookingBtn = new JButton("Cancel Booking");
    private JButton closeBtn = new JButton("Close");

    public CancelBookingWindow(MainWindow mw) {
        this.mw = mw;
        initialize();
    }

    private void initialize() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
        }
        setTitle("Cancel Booking");
        setSize(350, 220);
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(3, 2));
        topPanel.add(new JLabel("Customer ID : "));
        topPanel.add(custIdText);
        topPanel.add(new JLabel("Flight ID : "));
        topPanel.add(flightIdText);
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new GridLayout(1, 3));
        bottomPanel.add(new JLabel(" "));
        bottomPanel.add(cancelBookingBtn);
        bottomPanel.add(closeBtn);
        cancelBookingBtn.addActionListener(this);
        closeBtn.addActionListener(this);
        getContentPane().add(topPanel, BorderLayout.CENTER);
        getContentPane().add(bottomPanel, BorderLayout.SOUTH);
        setLocationRelativeTo(mw);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == cancelBookingBtn) {
            int confirm = JOptionPane.showConfirmDialog(this, "Confirm cancel booking?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                cancelBooking();
            }
        } else if (ae.getSource() == closeBtn) {
            setVisible(false);
        }
    }

    private void cancelBooking() {
        try {
            int customerId = Integer.parseInt(custIdText.getText());
            int flightId = Integer.parseInt(flightIdText.getText());
            Command cancelBooking = new CancelBooking(customerId, flightId);
            cancelBooking.execute(mw.getFlightBookingSystem());
            setVisible(false);
        } catch (NumberFormatException | FlightBookingSystemException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}