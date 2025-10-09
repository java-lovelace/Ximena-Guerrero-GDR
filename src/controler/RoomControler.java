package controler;

import domain.Room;
import service.RoomService;

import java.util.List;

public class RoomControler {
    private final RoomService roomService = new RoomService();

    public boolean createRoom(String state) {
        return roomService.createRoom(state);
    }
    public Room findRoomById(int id) {
        return roomService.findRoomById(id);
    }

    public List<Room> findAllRooms() {
        return roomService.findAllRooms();
    }

    public boolean updateRoom(Room room) {
        if (!roomService.updateRoom(room)){
            System.out.println("Error update room. RoomControler");
            return false;
        }
        return roomService.updateRoom(room);
    }

    public boolean deleteRoom(int id) {
        return roomService.deleteRoom(id);
    }


}
