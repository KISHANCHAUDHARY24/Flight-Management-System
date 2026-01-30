package gui;

import commands.AddBooking;
import commands.Command;
import main.FlightBookingSystemException;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 * Window to add booking.
 */
public class AddBookingWindow extends JFrame implements ActionListener {
    private MainWindow mw;
    private JTextField custIdText = new JTextField();
    private JTextField flightIdText = new JTextField();
    private JButton addBtn = new JButton("Issue");
    private JButton cancelBtn = new JButton("Cancel");

    public AddBookingWindow(MainWindow mw) {
        this.mw = mw;
        initialize();
    }

    private void initialize() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
        }
        setTitle("Issue a New Booking");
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
        bottomPanel.add(addBtn);
        bottomPanel.add(cancelBtn);
        addBtn.addActionListener(this);
        cancelBtn.addActionListener(this);
        getContentPane().add(topPanel, BorderLayout.CENTER);
        getContentPane().add(bottomPanel, BorderLayout.SOUTH);
        setLocationRelativeTo(mw);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == addBtn) {
            int confirm = JOptionPane.showConfirmDialog(this, "Confirm issue booking?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                addBooking();
            }
        } else if (ae.getSource() == cancelBtn) {
            setVisible(false);
        }
    }

    private void addBooking() {
        try {
            int customerId = Integer.parseInt(custIdText.getText());
            int flightId = Integer.parseInt(flightIdText.getText());
            Command addBooking = new AddBooking(customerId, flightId);
            addBooking.execute(mw.getFlightBookingSystem());
            setVisible(false);
        } catch (NumberFormatException | FlightBookingSystemException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}