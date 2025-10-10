package dao;
import domain.Booking;

import java.sql.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import database.ConfigDB;
import errors.DataAccessException;

public class BookingDAO {

    public boolean create (Booking booking) throws DataAccessException {
        Connection conn = ConfigDB.openConnection();
        String sql = "INSERT INTO bookings (id_room, book_date, start_time, end_time, booker) VALUES (?,?,?,?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, booking.getId_room());
            ps.setDate(2, Date.valueOf(booking.getBooking_date()));
            ps.setTime(3, Time.valueOf(booking.getStart_time()));
            ps.setTime(4, Time.valueOf(booking.getEnd_time()));
            ps.setString(5, booking.getBooked());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException("Error inserting booking into database", e);

        }
        return true;
    }

    public Booking findById(int id) throws DataAccessException {
        Connection conn = ConfigDB.openConnection();
        String sql = "SELECT * FROM bookings WHERE id_booking = ?";
        Booking booking = null;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                booking = new Booking();
                booking.setId_booking(rs.getInt("id_booking"));
                booking.setId_room(rs.getInt("id_room"));
                booking.setBooking_date(rs.getDate("book_date").toLocalDate());
                booking.setStart_time(rs.getTime("start_time").toLocalTime());
                booking.setEnd_time(rs.getTime("end_time").toLocalTime());
                booking.setBooked(rs.getString("booker"));
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error retrieving booking by ID", e);
        }
        return booking;
    }
    public  List<Booking> findAll() throws DataAccessException {
        Connection conn = ConfigDB.openConnection();
        String sql = "SELECT * FROM bookings";
        List<Booking> bookings = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setId_booking(rs.getInt("id_booking"));
                booking.setId_room(rs.getInt("id_room"));
                booking.setBooking_date(rs.getDate("book_date").toLocalDate());
                booking.setStart_time(rs.getTime("start_time").toLocalTime());
                booking.setEnd_time(rs.getTime("end_time").toLocalTime());
                booking.setBooked(rs.getString("booker"));
                bookings.add(booking);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error retrieving all bookings", e);
        }
        return bookings;
    }

    public boolean update (Booking booking) {
        Connection conn = ConfigDB.openConnection();
        String sql = "UPDATE bookings SET id_room = ?, book_date = ?, start_time = ?, end_time = ?, booker = ? WHERE id_booking = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, booking.getId_room());
            ps.setDate(2, Date.valueOf(booking.getBooking_date()));
            ps.setTime(3, Time.valueOf(booking.getStart_time()));
            ps.setTime(4, Time.valueOf(booking.getEnd_time()));
            ps.setString(5, booking.getBooked());
            ps.setInt(6, booking.getId_booking());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean delete (int idBooking) {
        Connection conn = ConfigDB.openConnection();
        String sql = "DELETE FROM bookings WHERE id_booking = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, idBooking);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public List<Booking> getByDateRoom (Date date, int idRoom) {
        Connection conn = ConfigDB.openConnection();
        String sql = "SELECT * FROM bookings WHERE book_date = ? AND id_room = ?";
        List<Booking> bookings = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setDate(1, date);
            ps.setInt(2, idRoom);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setId_booking(rs.getInt("id_booking"));
                booking.setId_room(rs.getInt("id_room"));
                booking.setBooking_date(rs.getDate("book_date").toLocalDate());
                booking.setStart_time(rs.getTime("start_time").toLocalTime());
                booking.setEnd_time(rs.getTime("end_time").toLocalTime());
                booking.setBooked(rs.getString("booker"));
                bookings.add(booking);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }


}
