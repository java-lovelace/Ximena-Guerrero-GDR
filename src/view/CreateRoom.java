package view;

import controler.RoomControler;
import util.Inputs;

import javax.swing.*;

public class CreateRoom {
    RoomControler roomControler = new RoomControler();
    public void menuCreateRoom() {
        String[] options = {"Available", "Unavailable", "Cancel"};
        String state;
        Integer chose = JOptionPane.showOptionDialog(
                null,
                "Is the room available?",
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
        System.out.println(state);
        if (roomControler.createRoom(state)) {
            JOptionPane.showMessageDialog(null, "Room created successfully",
                    "INFORMATION_MESSAGE", JOptionPane.INFORMATION_MESSAGE);
        } else {
            System.out.println("Error creating room. CreateRoom");
            JOptionPane.showMessageDialog(null, "Error creating room",
                    "ERROR_MESSAGE", JOptionPane.ERROR_MESSAGE);
        }
    }
}
