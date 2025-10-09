package domain;

import java.time.LocalDate;
import java.time.LocalTime;

public class Booking {
    private int id_booking;
    private int id_room;
    private LocalDate booking_date;
    private LocalTime start_time;
    private LocalTime end_time;
    private String booked;

    public Booking() {
    }

    public Booking(int id_booking, int id_room, LocalDate booking_date, LocalTime start_time, LocalTime end_time, String booked) {
        this.id_booking = id_booking;
        this.id_room = id_room;
        this.booking_date = booking_date;
        this.start_time = start_time;
        this.end_time = end_time;
        this.booked = booked;
    }

    public int getId_booking() {
        return id_booking;
    }

    public void setId_booking(int id_booking) {
        this.id_booking = id_booking;
    }

    public int getId_room() {
        return id_room;
    }

    public void setId_room(int id_room) {
        this.id_room = id_room;
    }

    public LocalDate getBooking_date() {
        return booking_date;
    }

    public void setBooking_date(LocalDate booking_date) {
        this.booking_date = booking_date;
    }

    public LocalTime getStart_time() {
        return start_time;
    }

    public void setStart_time(LocalTime start_time) {
        this.start_time = start_time;
    }

    public LocalTime getEnd_time() {
        return end_time;
    }

    public void setEnd_time(LocalTime end_time) {
        this.end_time = end_time;
    }

    public String getBooked() {
        return booked;
    }

    public void setBooked(String booked) {
        this.booked = booked;
    }

    @Override
    public String toString() {
        return  "Id booking: " + id_booking +
                ", id room: " + id_room +
                ", booking date: " + booking_date +
                ", start time: " + start_time +
                ", end time: " + end_time +
                ", booked: '" + booked + '\'';
    }
}
