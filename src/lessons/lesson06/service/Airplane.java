package lessons.lesson06.service;

import java.time.LocalDateTime;
import java.util.*;
import lessons.lesson06.enums.SeatClass;
import lessons.lesson06.exceptions.BookingException;
import lessons.lesson06.model.Seat;


public class Airplane {
    private final Map<Integer, Seat> seats = new LinkedHashMap<>();

    public Airplane(int totalSeats) {
        if (totalSeats < 1) throw new IllegalArgumentException("totalSeats должен быть >= 1");
        for (int i = 1; i <= totalSeats; i++) {
            seats.put(i, new Seat(i, SeatClass.ofSeatNumber(i)));
        }
    }

    public void loadSeats(Collection<Seat> loadedSeats) {
        seats.clear();
        List<Seat> sorted = loadedSeats.stream().sorted(Comparator.comparingInt(Seat::getNumber)).toList();
        for (Seat s : sorted) {
            seats.put(s.getNumber(), s);
        }
    }

    public Collection<Seat> allSeats() {
        return Collections.unmodifiableCollection(seats.values());
    }

    public Seat getSeat(int number) {
        return seats.get(number);
    }

    public void bookSeat(int number, String fullName) throws BookingException {
        Seat s = seats.get(number);
        if (s == null) throw new BookingException("Места с номером " + number + " не существует.");
        s.book(fullName);
    }

    public void cancelBooking(int number) throws BookingException {
        Seat s = seats.get(number);
        if (s == null) throw new BookingException("Места с номером " + number + " не существует.");
        s.cancel();
    }

    public String viewAllSeatsCompact() {
        StringBuilder sb = new StringBuilder();
        sb.append("Состояние мест (").append(LocalDateTime.now()).append("):\n");
        for (Seat s : seats.values()) {
            sb.append(String.format("%2d [%s] %s\n",
                s.getNumber(), s.getSeatClass(),
                s.isBooked() ? ("Забронировано клиентом " + s.getPassengerName()) : "Свободно"));
        }
        return sb.toString();
    }

    public String viewSeatInfo(int number) throws BookingException {
        Seat s = seats.get(number);
        if (s == null) throw new BookingException("Места с номером " + number + " не существует.");
        return s.toString();
    }

    public List<Seat> toList() {
        return new ArrayList<>(seats.values());
    }
}