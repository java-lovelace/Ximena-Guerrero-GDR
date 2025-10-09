package service;
import domain.Booking;
import dao.BookingDAO;

import java.sql.Date;
import java.time.*;
import java.util.List;
import java.util.ArrayList;


public class BookingService {
    private final BookingDAO bookingDAO = new BookingDAO();


    public boolean createBooking(int roomId, LocalDate bookingDate, LocalTime startTime, LocalTime endTime, String booked) {
        Booking booking = new Booking();
        booking.setId_room(roomId);
        booking.setBooking_date(bookingDate);
        booking.setStart_time(startTime);
        booking.setEnd_time(endTime);
        booking.setBooked(booked);
        return bookingDAO.create(booking);
        // add error
    }

    public Booking getBookingById(int id) {
        return bookingDAO.findById(id);
        // add error
    }

    public List<Booking> getAllBookings() {
        return bookingDAO.findAll();
        // add error
    }

    public boolean updateBooking(Booking booking) {
        return bookingDAO.update(booking);
        // add error
    }

    public boolean deleteBooking(int id) {
        return bookingDAO.delete(id);
        // add error
    }

    public List<Booking> getBookingsByDateRoom(LocalDate date, int idRoom) {
        Date dateSQL = Date.valueOf(date);
        List<Booking> bookings = new ArrayList<>();
        bookings = bookingDAO.getByDateRoom(dateSQL, idRoom);
        return bookings;
        // add error
    }
}
