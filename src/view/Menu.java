package view;

import javax.swing.*;

public class Menu {
    public void displayMainMenu() {
        int selection = -2;

        do {
            // menu options for the button dialog
            String[] options = {"Create Booking", "List Bookings", "Cancel Booking", "Find Booking", "List Bookings by room and date", "Create Room", "Update Room",  "List Rooms","Delete Room", "Exit"};
            selection = JOptionPane.showOptionDialog(
                    null,
                    "Menu options",
                    "",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
            // if the user press cancel return
            if (selection == -1) {
                return;
            }
            // switch case for the menu options
            switch (selection) {
                case 0:
                    CreateBooking createBooking = new CreateBooking();
                    createBooking.menuCreateBooking();
                    break;
                case 1:
                    ListBookings listBookings = new ListBookings();
                    listBookings.displayBookings();
                    break;
                case 2:
                    CancelBooking cancelBooking = new CancelBooking();
                    cancelBooking.displayCancelBooking();
                    break;
                case 3:
                    FindBooking findBooking = new FindBooking();
                    findBooking.displayFindBooking();
                    break;
                case 4:
                    ListRoomDate listRoomDate = new ListRoomDate();
                    listRoomDate.displayListRoomDate();
                    break;
                case 5:
                    CreateRoom createRoom = new CreateRoom();
                    createRoom.menuCreateRoom();
                    break;
                case 6:
                    UpdateRoom updateRoom = new UpdateRoom();
                    updateRoom.displayUpdateRoom();
                    break;
                case 7:
                    ListRooms listRooms = new ListRooms();
                    listRooms.displayListRooms();
                    break;
                case 8:
                    DeleteRoom deleteRoom = new DeleteRoom();
                    deleteRoom.displayDeleteRoom();
                    break;
                case 9:
                    JOptionPane.showMessageDialog(null, "Thank you for using our services");
                    return;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option");
            }
        } while (selection != 9);
    }
}