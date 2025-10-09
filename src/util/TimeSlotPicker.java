package util;

import dao.BookingDAO;
import domain.Booking;

import javax.swing.*;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


public class TimeSlotPicker {

    // Create a time frame with start and end times
    public static class Frame {
        private LocalTime start;
        private LocalTime end;

        public Frame() {}

        public Frame(LocalTime start, LocalTime end) {
            this.start = start;
            this.end = end;
        }
        public LocalTime getStart() { return start; }
        public LocalTime getEnd()    { return end; }

        // Check if this frame overlaps with another
        public boolean overlapWith(Frame other) {
            return !(this.end.compareTo(other.start) <= 0 || this.start.compareTo(other.end) >= 0);
        }
        @Override public String toString() { return start + " - " + end; }
    }

    // Generate time frames between given hours with specified duration (6 - 22) 90 min
    public static List<Frame> generateFrames(int minHour, int maxHour, int minutesDuration) {
        if (minutesDuration <= 0) throw new IllegalArgumentException("Invalid duration");
        if (minHour < 0 || minHour > 23) throw new IllegalArgumentException("Invalid minHour");
        if (maxHour < 0 || maxHour > 23) throw new IllegalArgumentException("Invalid maxHour");
        if (minHour >= maxHour) throw new IllegalArgumentException("minHour must be less than maxHour");
        List<Frame> frames = new ArrayList<>();
        LocalTime minFrame = LocalTime.of(minHour, 0);
        LocalTime maxFrame = LocalTime.of(maxHour, 0);
        // Generate frames from min to max checking duration fits
        for (LocalTime t = minFrame; !t.plusMinutes(minutesDuration).isAfter(maxFrame); t = t.plusMinutes(minutesDuration)) {
            frames.add(new Frame(t, t.plusMinutes(minutesDuration)));
        }
        return frames;
    }

    // Convert bookings to occupied frames list
    private static List<Frame> alreadyTaken(List<Booking> bookings) {
        List<Frame> taken = new ArrayList<>();
        for (Booking b : bookings) {
            taken.add(new Frame(b.getStart_time(), b.getEnd_time()));
        }
        return taken;
    }

    // Filter the frames to get only the free ones
    private static List<Frame> freeFrames(List<Frame> frames, List<Frame> takenFrames) {
        List<Frame> freeFrames = new ArrayList<>();
        ext:
        for (Frame c : frames) {
            for (Frame o : takenFrames) {
                if (c.overlapWith(o)) continue ext;
            }
            freeFrames.add(c);
        }
        return freeFrames;
    }

    // Main method to choose a free time slot for a given date and room
    public static Frame askTimeSlot(LocalDate date, int idRoom,
                                  int minHour, int maxHour, int minutesDuration) {

        // Bring the bookings for that date and room
        BookingDAO bookingDAO = new BookingDAO();
        List<Booking> bookings = bookingDAO.getByDateRoom(Date.valueOf(date), idRoom);


        // Generate the frames, get the occupied ones and filter the free ones
        List<Frame> frames = generateFrames(minHour, maxHour, minutesDuration);
        List<Frame> takenFrames = alreadyTaken(bookings);
        List<Frame> freeFrames = freeFrames(frames, takenFrames);

        if (freeFrames.isEmpty()) {
            JOptionPane.showMessageDialog(null, "There are no available time slots on " + date+" for room " + idRoom);
            return null;
        }

        // Show dialog to select one of the free frames
        Frame selection = (Frame) JOptionPane.showInputDialog(
                null,
                "Select one frame:",
                "Frames:",
                JOptionPane.QUESTION_MESSAGE,
                null,
                freeFrames.toArray(),
                freeFrames.get(0)
        );
        return selection;
    }
}