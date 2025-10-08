package service;

import dao.RoomDAO;
import domain.Room;
import java.util.List;


public class RoomService {
    private final RoomDAO roomDAO = new RoomDAO();

    public boolean createRoom(String state) {
        Room room = new Room();
        return roomDAO.create(room);
    }
    public Room findRoomById(int id) {
        return roomDAO.findById(id);
    }
    public List<Room> findAllRooms() {
        return roomDAO.findAll();
    }
    public boolean updateRoom(Room room) {
        return roomDAO.update(room);
    }
    public boolean deleteRoom(int id) {
        return roomDAO.delete(id);
    }
}
