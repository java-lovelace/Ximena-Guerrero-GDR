package view;

import controler.BookingControler;

import util.Inputs;
import util.SimpleDateCombo;
import util.TimeSlotPicker;
import util.TimeSlotPicker.Frame;

import controler.RoomControler;
import domain.Room;

import java.time.*;
import javax.swing.*;
import java.util.Optional;

public class CreateBooking {
    private final BookingControler bookingControler = new BookingControler();
    private final RoomControler roomControler = new RoomControler();
    private final SimpleDateCombo simpleDateCombo = new SimpleDateCombo();
    private final TimeSlotPicker timeSlotPicker = new TimeSlotPicker();

    public void menuCreateBooking() {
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
            } else {
                String state = room.getState();
                if (state.equals("Unavailable")) {
                    System.out.println("Room is unavailable. CreateBooking");
                    JOptionPane.showMessageDialog(null, "Room is unavailable",
                            "WARNING_MESSAGE", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            }
            break;
        } while (true);

        LocalDate today = LocalDate.now();
        LocalDate oneYear = today.plusYears(1);
        LocalDate dateInput;
        do {
            dateInput = simpleDateCombo.askDate("Select a date");
            if (dateInput == null) {
                return;
            }
            System.out.println("Date input: " + dateInput);
            if (!dateInput.isAfter(today) || dateInput.isAfter(oneYear)) {
                System.out.println("Invalide date. CreateBooking");
                JOptionPane.showMessageDialog(null, "Invalid date. Must be future and not pass one year",
                        "WARNING_MESSAGE", JOptionPane.WARNING_MESSAGE);
                continue;
            }
            break;
        } while (true);

        Frame frame = new Frame();
        do {
            frame = timeSlotPicker.askTimeSlot(dateInput, idRoom, 6, 22, 90);
            if (frame == null) {
                return;
            }
            LocalTime startTime = frame.getStart();
            LocalTime endTime = frame.getEnd();
            if (startTime == null || endTime == null) {
                System.out.println("Invalide time. CreateBooking");
                JOptionPane.showMessageDialog(null, "Invalid time",
                        "WARNING_MESSAGE", JOptionPane.WARNING_MESSAGE);
                continue;
            }
            break;
        } while (true);
        String booked = Inputs.requestString("Booked for (name): ");
        if (booked == null) {
            return;
        }
        String message = "Room id: " + idRoom + "\n" +
                "Booking date: " + dateInput + "\n" +
                "Start time: " + frame.getStart() + "\n" +
                "End time: " + frame.getEnd() + "\n" +
                "Booked for: " + booked + "\n" +
                "Are you sure you want to create this booking?";
        int dialogButton = JOptionPane.YES_NO_OPTION;
        int dialogResult = JOptionPane.showConfirmDialog(null, message, "Warning", dialogButton);
        if (dialogResult == JOptionPane.YES_OPTION) {
            if(bookingControler.createBooking(idRoom, dateInput, frame.getStart(), frame.getEnd(), booked)){
                JOptionPane.showMessageDialog(null, "Booking created successfully");
            }
            else{
                System.out.println("Error creating booking. CreateBooking");
                JOptionPane.showMessageDialog(null, "Error creating booking",
                        "WARNING_MESSAGE", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } else {
            JOptionPane.showMessageDialog(null, "Operation cancelled");
        }
    }
}
