package view;

import controler.BookingControler;

import javax.swing.*;

import domain.Booking;
import util.Inputs;


public class CancelBooking {
    private final BookingControler bookingControler = new BookingControler();

    public void displayCancelBooking() {
        Integer idBooking;
        do {
            idBooking = Inputs.requestInteger("Booking id for cancel: ");
            // if the user press cancel return to the main menu
            if (idBooking == null) {
                return;
            }
            // check if the booking exists
            Booking booking = bookingControler.findBookingById(idBooking);
            if (booking == null) {
                System.out.println("Booking not found by Id. CancelBooking");
                JOptionPane.showMessageDialog(null, "Booking not found",
                        "WARNING_MESSAGE", JOptionPane.WARNING_MESSAGE);
                continue;
            }
            try {
                int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to cancel this booking?\n" + booking.toString(), "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    boolean success = bookingControler.deleteBooking(idBooking);
                    if (success) {
                        JOptionPane.showMessageDialog(null, "Booking cancelled successfully.");
                    } else {
                        System.out.println("Failed to cancel the booking. CancelBooking");
                        JOptionPane.showMessageDialog(null, "Failed to cancel the booking. Please try again.");
                    }
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid booking ID format.");
            }
            break;
        } while (true);

    }
}
