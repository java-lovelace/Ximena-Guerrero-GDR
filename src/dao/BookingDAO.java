package dao;
import domain.Booking;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import database.ConfigDB;

public class BookingDAO {

    public boolean create (Booking booking){
        Connection conn = ConfigDB.openConnection();
        String sql = "INSERT INTO bookings (id_room, booking_date, start_time, end_time, booked) VALUES (?,?,?,?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, booking.getId_room());
            ps.setDate(2, Date.valueOf(booking.getBooking_date()));
            ps.setTime(3, Time.valueOf(booking.getStart_time()));
            ps.setTime(4, Time.valueOf(booking.getEnd_time()));
            ps.setString(5, booking.getBooked());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public Booking findById(int id) {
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
                booking.setBooking_date(rs.getDate("booking_date").toLocalDate());
                booking.setStart_time(rs.getTime("start_time").toLocalTime());
                booking.setEnd_time(rs.getTime("end_time").toLocalTime());
                booking.setBooked(rs.getString("booked"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return booking;
    }
    public  List<Booking> findAll() {
        Connection conn = ConfigDB.openConnection();
        String sql = "SELECT * FROM bookings";
        List<Booking> bookings = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setId_booking(rs.getInt("id_booking"));
                booking.setId_room(rs.getInt("id_room"));
                booking.setBooking_date(rs.getDate("booking_date").toLocalDate());
                booking.setStart_time(rs.getTime("start_time").toLocalTime());
                booking.setEnd_time(rs.getTime("end_time").toLocalTime());
                booking.setBooked(rs.getString("booked"));
                bookings.add(booking);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }

    public boolean update (Booking booking) {
        Connection conn = ConfigDB.openConnection();
        String sql = "UPDATE bookings SET id_room = ?, booking_date = ?, start_time = ?, end_time = ?, booked = ? WHERE id_booking = ?";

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

    public boolean delete (Booking booking) {
        Connection conn = ConfigDB.openConnection();
        String sql = "DELETE FROM bookings WHERE id_booking = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, booking.getId_booking());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public List<Booking> getByDateRoom (Date date, int id_room) {
        Connection conn = ConfigDB.openConnection();
        String sql = "SELECT * FROM bookings WHERE booking_date = ? AND id_room = ?";
        List<Booking> bookings = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setDate(1, date);
            ps.setInt(2, id_room);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setId_booking(rs.getInt("id_booking"));
                booking.setId_room(rs.getInt("id_room"));
                booking.setBooking_date(rs.getDate("booking_date").toLocalDate());
                booking.setStart_time(rs.getTime("start_time").toLocalTime());
                booking.setEnd_time(rs.getTime("end_time").toLocalTime());
                booking.setBooked(rs.getString("booked"));
                bookings.add(booking);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }
}
