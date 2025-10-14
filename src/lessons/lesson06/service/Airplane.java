package lessons.lesson06.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import lessons.lesson06.enums.SeatClass;
import lessons.lesson06.enums.SeatStatus;
import lessons.lesson06.exceptions.BookingException;
import lessons.lesson06.model.Seat;



public class Airplane {
    private final Map<Integer, Seat> seats = new LinkedHashMap<>();
    private LocalDate flightDate; // добавил дату вылета
    //    public static final long EXPIRATION_MINUTES = 1L;
    public static final long EXPIRATION_MINUTES = 24L;

    public Airplane(int totalSeats, LocalDate flightDate) {
        if (totalSeats < 1) throw new IllegalArgumentException("totalSeats должен быть >= 1");
        this.flightDate = flightDate;
        for (int i = 1; i <= totalSeats; i++) {
            seats.put(i, new Seat(i, SeatClass.ofSeatNumber(i)));
        }
    }

    public LocalDate getFlightDate() { return flightDate; }
    public void setFlightDate(LocalDate flightDate) { this.flightDate = flightDate; }


    public void loadSeats(Collection<Seat> loadedSeats) {
        seats.clear();
        // Сохраняем порядок по номеру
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

    public void payBooking(int number) throws BookingException {
        Seat s = seats.get(number);
        if (s == null) throw new BookingException("Места с номером " + number + " не существует.");
        s.pay();
    }

    public void cleanupExpiredBookings() {
        for (Seat s : seats.values()) {
            boolean expired = s.expireIfOlderThanMinutes(EXPIRATION_MINUTES);
        }
    }

    public String viewAllSeatsCompact() {
        cleanupExpiredBookings();

        StringBuilder sb = new StringBuilder();
        sb.append("Дата вылета: ").append(flightDate == null ? "N/A" : flightDate).append("\n");
        sb.append("Состояние мест (").append(LocalDateTime.now()).append("):\n");
        for (Seat s : seats.values()) {
            sb.append(String.format("%2d [%s] %s",
                    s.getNumber(), s.getSeatClass(),
                    s.getStatus()));
            if (s.getStatus() == SeatStatus.BOOKED || s.getStatus() == SeatStatus.PAID) {
                sb.append(" by ").append(s.getPassengerName());
                if (s.getBookingTime() != null) sb.append(" (Забронировано в ").append(s.getBookingTime()).append(")");
            } else {
                sb.append(" Свободно");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public String viewSeatInfo(int number) throws BookingException {
        Seat s = seats.get(number);
        if (s == null) throw new BookingException("Места с номером " + number + " не существует.");
        s.expireIfOlderThanMinutes(EXPIRATION_MINUTES);
        return s.toString();
    }

    public List<Seat> toList() {
        return new ArrayList<>(seats.values());
    }
}