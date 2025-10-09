package controler;

import dao.BookingDAO;
import domain.Booking;
import service.BookingService;

import java.time.*;
import java.util.List;

public class BookingControler {
    private final BookingService bookingService = new BookingService();

    public boolean createBooking(int id_room, LocalDate booking_date, LocalTime start_time, LocalTime end_time, String booked) {
        return bookingService.createBooking(id_room, booking_date, start_time, end_time, booked);
    }
    public Booking findBookingById(int id) {
        return bookingService.getBookingById(id);
    }

    public List<Booking> findAllBookings() {
        if (bookingService.getAllBookings().isEmpty()) {
            System.out.println("No bookings found. BookingControler");
            return null;
        }
        return bookingService.getAllBookings();
    }

    public boolean updateBooking(Booking booking) {
        return bookingService.updateBooking(booking);
    }

    public boolean deleteBooking(int id) {
        if (!bookingService.deleteBooking(id)) {
            System.out.println("Booking not found by Id, booking not delet. BookingControler");
            return false;
        }
        return bookingService.deleteBooking(id);
    }

    public List<Booking> getBookingsByDateRoom(LocalDate date, int idRoom){
        if (bookingService.getBookingsByDateRoom(date, idRoom).isEmpty()) {
            System.out.println("No bookings found with filter. BookingControler");
            return null;
        }
        return bookingService.getBookingsByDateRoom(date, idRoom);

    }





}
