package dao;
import domain.Room;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import database.ConfigDB;

public class RoomDAO {

    public boolean create(Room room) {
        Connection conn = ConfigDB.openConnection();
        String sql = "INSERT INTO rooms (state) VALUES (?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, room.getState());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public Room findById(int id) {
        Connection conn = ConfigDB.openConnection();
        String sql = "SELECT * FROM rooms WHERE id_room = ?";
        Room room = null;

        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                room = new Room();
                room.setId_room(rs.getInt("id_room"));
                room.setState(rs.getString("state"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return room;
    }

    public List<Room> findAll() {
        Connection conn = ConfigDB.openConnection();
        String sql = "SELECT * FROM rooms";
        List<Room> rooms = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Room room = new Room();
                room.setId_room(rs.getInt("id_room"));
                room.setState(rs.getString("state"));
                rooms.add(room);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rooms;
    }

    public Boolean update (Room room) {
        Connection conn = ConfigDB.openConnection();
        String sql = "UPDATE rooms SET state = ? WHERE id_room = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, room.getState());
            ps.setInt(2,room.getId_room());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public Boolean delete (int id) {
        Connection conn = ConfigDB.openConnection();
        String sql = "DELETE FROM rooms WHERE id_room = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }


}
