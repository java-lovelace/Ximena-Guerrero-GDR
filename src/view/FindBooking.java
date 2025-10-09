package view;

import controler.BookingControler;

import javax.swing.*;

import domain.Booking;
import util.Inputs;

public class FindBooking {
    private final BookingControler bookingControler = new BookingControler();

    public void displayFindBooking() {
        Integer idBooking;
        do {
            idBooking = Inputs.requestInteger("Booking id for find: ");
            // if the user press cancel return to the main menu
            if (idBooking == null) {
                return;
            }
            // check for the booking with id
            Booking booking = bookingControler.findBookingById(idBooking);
            if (booking == null) {
                System.out.println("Booking not found. FindBooking");
                JOptionPane.showMessageDialog(null, "Booking not found",
                        "WARNING_MESSAGE", JOptionPane.WARNING_MESSAGE);
                continue;
            }
            JOptionPane.showMessageDialog(null, booking.toString());
            break;
        } while (true);
    }
}
