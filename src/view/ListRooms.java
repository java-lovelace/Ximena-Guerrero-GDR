package view;

import controler.RoomControler;
import domain.Room;
import util.Inputs;

import javax.swing.*;

public class ListRooms {
    RoomControler roomControler = new RoomControler();

    public void displayListRooms () {
        String listRoom = "List rooms\n";
        if (roomControler.findAllRooms() == null) {
            JOptionPane.showMessageDialog(null, "No rooms found");
            return;
        }
        for (Object i :  roomControler.findAllRooms()) {
            Room rooms = (Room) i;
            listRoom += rooms.toString() + "\n";
        }
        JOptionPane.showMessageDialog(null, listRoom);

    }
}
