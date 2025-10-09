package view;

import controler.BookingControler;

import domain.Booking;

import javax.swing.*;


public class ListBookings {
    private final BookingControler bookingControler = new BookingControler();
    public void displayBookings() {
        String listBooking = "List bookings\n";
        if (bookingControler.findAllBookings() == null) {
            JOptionPane.showMessageDialog(null, "No bookings found");
            return;
        }
        for (Object i :  bookingControler.findAllBookings()) {
            Booking objBooking = (Booking) i;
            listBooking += objBooking.toString() + "\n";
        }
        JOptionPane.showMessageDialog(null, listBooking);
    }
}
