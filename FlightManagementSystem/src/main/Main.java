package main;

import commands.Command;
import data.FlightBookingSystemData;
import model.FlightBookingSystem;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Entry point.
 */
public class Main {
    public static void main(String[] args) throws IOException, FlightBookingSystemException {
        FlightBookingSystem fbs = FlightBookingSystemData.load();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Flight Booking System Started");
        System.out.println(commands.Command.HELP_MESSAGE);

        while (true) {
            System.out.print("\n> ");
            String line = br.readLine().trim();

            if (line.equals("0")) {
                System.out.println("Goodbye!");
                break;
            }

            try {
            	Command command = CommandParser.parse(line);
                if (command != null) {
                    command.execute(fbs);
                }
            } catch (FlightBookingSystemException ex) {
                System.out.println("ERROR: " + ex.getMessage());
            }
        }

        FlightBookingSystemData.store(fbs);
        System.exit(0);
    }
}