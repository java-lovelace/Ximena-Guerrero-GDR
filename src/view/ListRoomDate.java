package view;

import controler.BookingControler;
import controler.RoomControler;

import domain.Booking;
import util.Inputs;
import util.SimpleDateCombo;

import domain.Room;
import util.TimeSlotPicker;

import java.time.*;
import javax.swing.*;
import java.util.List;




public class ListRoomDate {
    private final BookingControler bookingControler = new BookingControler();
    private final RoomControler roomControler = new RoomControler();
    private final SimpleDateCombo simpleDateCombo = new SimpleDateCombo();
    private final TimeSlotPicker timeSlotPicker = new TimeSlotPicker();
    public void displayListRoomDate() {
        Integer idRoom;
        do {
            idRoom = Inputs.requestInteger("Room id: ");
            // if the user press cancel return to the main menu
            if (idRoom == null) {
                return;
            }
            // check if the room exists
            Room room = roomControler.findRoomById(idRoom);

            if (room == null) {
                System.out.println("Room not found by Id. CreateBooking");
                JOptionPane.showMessageDialog(null, "Room not found",
                        "WARNING_MESSAGE", JOptionPane.WARNING_MESSAGE);
                continue;
            }
            break;
        } while (true);

        LocalDate dateInput;
        do {
            dateInput = simpleDateCombo.askDate("Select a date");
            if (dateInput == null) {
                return;
            }
            break;
        } while (true);
        String listBooking = "List bookings\n";
        if (bookingControler.getBookingsByDateRoom(dateInput, idRoom) == null) {
            System.out.println("No booking found filter. ListRoomDate");
            JOptionPane.showMessageDialog(null, "No bookings found");
            return;
        }
        for (Object i :  bookingControler.getBookingsByDateRoom(dateInput, idRoom)) {
            Booking objBooking = (Booking) i;
            listBooking += objBooking.toString() + "\n";
        }
        JOptionPane.showMessageDialog(null, listBooking);
    }

}
