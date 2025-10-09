package view;

import controler.RoomControler;
import domain.Room;
import util.Inputs;

import javax.swing.*;

public class UpdateRoom {
    RoomControler roomControler = new RoomControler();

    public void displayUpdateRoom() {
        Integer idRoom;
        Room room = new Room();
        do {
            idRoom = Inputs.requestInteger("Room id: ");
            // if the user press cancel return to the main menu
            if (idRoom == null) {
                return;
            }
            // check if the room exists
            room = roomControler.findRoomById(idRoom);

            if (room == null) {
                System.out.println("Room not found by Id. CreateBooking");
                JOptionPane.showMessageDialog(null, "Room not found",
                        "WARNING_MESSAGE", JOptionPane.WARNING_MESSAGE);
                continue;
            }
            break;
        } while (true);
        try {
            int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to update this room?\n" + room.toString(), "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String[] options = {"Available", "Unavailable", "Cancel"};
                String state;
                Integer chose = JOptionPane.showOptionDialog(
                        null,
                        "What is the update?",
                        "",
                        JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
                // in case of cancel return to the main menu
                if (chose == -1 || chose == 2) {
                    return;
                }
                if (chose == 0) {
                    state = "Available";
                } else {
                    state = "Unavailable";
                }
                room.setState(state);
                System.out.println(state);
                if (roomControler.updateRoom(room)) {
                    JOptionPane.showMessageDialog(null, "Room update successfully",
                            "INFORMATION_MESSAGE", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    System.out.println("Error update room. UpdateRoom");
                    JOptionPane.showMessageDialog(null, "Error creating room",
                            "ERROR_MESSAGE", JOptionPane.ERROR_MESSAGE);
                }


            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid booking ID format.");
        }
    }
}
