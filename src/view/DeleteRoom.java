package view;

import controler.RoomControler;
import util.Inputs;

import javax.swing.*;

public class DeleteRoom {
    RoomControler roomControler = new RoomControler();

    public void displayDeleteRoom (){
        Integer idRoom;
        do {
            idRoom = Inputs.requestInteger("Room id: ");
            // if the user press cancel return to the main menu
            if (idRoom == null) {
                return;
            }

            if (!roomControler.deleteRoom(idRoom)) {
                System.out.println("Room not found by Id. CreateBooking");
                JOptionPane.showMessageDialog(null, "Room not found",
                        "WARNING_MESSAGE", JOptionPane.WARNING_MESSAGE);
                continue;
            }
            JOptionPane.showMessageDialog(null, "Room "+idRoom+" delete");
            break;
        } while (true);


    }
}
