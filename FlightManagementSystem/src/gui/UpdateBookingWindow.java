package gui;

import commands.EditBooking;
import commands.Command;
import main.FlightBookingSystemException;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 * Window to update booking.
 */
public class UpdateBookingWindow extends JFrame implements ActionListener {
    private MainWindow mw;
    private JTextField bookingIdText = new JTextField();
    private JTextField newFlightIdText = new JTextField();
    private JButton updateBtn = new JButton("Update");
    private JButton cancelBtn = new JButton("Cancel");

    public UpdateBookingWindow(MainWindow mw) {
        this.mw = mw;
        initialize();
    }

    private void initialize() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
        }
        setTitle("Update Booking");
        setSize(350, 220);
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(3, 2));
        topPanel.add(new JLabel("Booking ID : "));
        topPanel.add(bookingIdText);
        topPanel.add(new JLabel("New Flight ID : "));
        topPanel.add(newFlightIdText);
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new GridLayout(1, 3));
        bottomPanel.add(new JLabel(" "));
        bottomPanel.add(updateBtn);
        bottomPanel.add(cancelBtn);
        updateBtn.addActionListener(this);
        cancelBtn.addActionListener(this);
        getContentPane().add(topPanel, BorderLayout.CENTER);
        getContentPane().add(bottomPanel, BorderLayout.SOUTH);
        setLocationRelativeTo(mw);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == updateBtn) {
            int confirm = JOptionPane.showConfirmDialog(this, "Confirm update booking?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                updateBooking();
            }
        } else if (ae.getSource() == cancelBtn) {
            setVisible(false);
        }
    }

    private void updateBooking() {
        try {
            int bookingId = Integer.parseInt(bookingIdText.getText());
            int newFlightId = Integer.parseInt(newFlightIdText.getText());
            Command editBooking = new EditBooking(bookingId, newFlightId);
            editBooking.execute(mw.getFlightBookingSystem());
            setVisible(false);
        } catch (NumberFormatException | FlightBookingSystemException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}