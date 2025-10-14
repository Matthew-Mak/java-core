package lessons.lesson06.model;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;
import lessons.lesson06.enums.SeatClass;
import lessons.lesson06.exceptions.BookingException;
import lessons.lesson06.enums.SeatStatus;


public class Seat {
    private final int number;
    private final SeatClass seatClass;
    private SeatStatus status;
    private String passengerName; // если значение не задано, значит место свободно
    private LocalDateTime bookingTime;

    public Seat(int number, SeatClass seatClass) {
        this.number = number;
        this.seatClass = Objects.requireNonNull(seatClass);
        this.passengerName = "";
        this.status = SeatStatus.FREE;
        this.bookingTime = null;
    }

    public int getNumber() {
        return number;
    }

    public SeatClass getSeatClass() {
        return seatClass;
    }

    public boolean isBooked() {
        return passengerName != null && !passengerName.isBlank();
    }

    public String getPassengerName() {
        return passengerName;
    }

    public SeatStatus getStatus() {
        return status;
    }

    public LocalDateTime  getBookingTime() {
        return bookingTime;
    }


    public void book(String fullName) throws BookingException {
        if (fullName == null || fullName.isBlank()) {
            throw new BookingException("Имя пассажира не может быть пустым.");
        }
        if (fullName.contains("|")) {
            throw new BookingException("Имя не может содержать символ '|'.");
        }
        if (isBooked()) {
            throw new BookingException("Место " + number + " уже забронировано.");
        }
        this.passengerName = fullName.trim();
        this.bookingTime = LocalDateTime.now();
        this.status = SeatStatus.BOOKED;
    }

    public void cancel() throws BookingException {
        if (!isBooked()) {
            throw new BookingException("Место " + number + " не забронировано.");
        }
        this.passengerName = "";
        this.bookingTime = null;
        this.status = SeatStatus.FREE;
    }

    public void pay() throws BookingException {
        if (status != SeatStatus.BOOKED) {
            throw new BookingException("Оплатить можно только забронированное место (BOOKED).");
        }
        this.status = SeatStatus.PAID;
    }

    // Сброс бронированния
    public boolean expireIfOlderThanMinutes(long minutes) {
        if (status != SeatStatus.BOOKED || bookingTime == null) return false;
        Duration diff = Duration.between(bookingTime, LocalDateTime.now());
        if (diff.toMinutes() >= minutes) {
            this.passengerName = "";
            this.status = SeatStatus.FREE;
            this.bookingTime = null;
            return true;
        }
        return false;
    }


    @Override
    public String toString() {
        return String.format("Место %2d [%s] - %s",
                number, seatClass, isBooked() ? ("Забронировано клиентом: " + passengerName) : "Свободно");
    }


    public String toDataLine() {
        String time = bookingTime == null ? "" : bookingTime.toString();
        return number + "|" + seatClass + "|" + status + "|" + (passengerName == null ? "" : passengerName) + "|" + time;
    }

    public static Seat fromDataLine(String line) throws BookingException {
        // seatNumber|seatClass|status|passengerName|bookingDateTime
        String[] parts = line.split("\\|", -1);
        if (parts.length < 3) throw new BookingException("Неверный формат данных: " + line);
        try {
            int number = Integer.parseInt(parts[0]);
            SeatClass sc = SeatClass.valueOf(parts[1]);
            SeatStatus st = SeatStatus.valueOf(parts[2]);
            Seat s = new Seat(number, sc);
            s.status = st;
            if (parts.length >= 4 && !parts[3].isBlank()) {
                s.passengerName = parts[3];
            } else {
                s.passengerName = "";
            }
            if (parts.length >= 5 && !parts[4].isBlank()) {
                s.bookingTime = LocalDateTime.parse(parts[4]);
            } else {
                s.bookingTime = null;
            }
            // Если статус FREE, поле следует очистить
            if (s.status == SeatStatus.FREE) {
                s.passengerName = "";
                s.bookingTime = null;
            }
            return s;
        } catch (Exception e) {
            throw new BookingException("Ошибка при чтении данных: " + e.getMessage());
        }
    }
}
