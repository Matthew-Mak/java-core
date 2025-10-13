package lessons.lesson06.model;

import java.util.Objects;
import lessons.lesson06.enums.SeatClass;
import lessons.lesson06.exceptions.BookingException;

/**
 * Место в самолёте.
 */
public class Seat {
    private final int number;
    private final SeatClass seatClass;
    private String passengerName; // null or empty == свободно

    public Seat(int number, SeatClass seatClass) {
        this.number = number;
        this.seatClass = Objects.requireNonNull(seatClass);
        this.passengerName = "";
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
    }

    public void cancel() throws BookingException {
        if (!isBooked()) {
            throw new BookingException("Место " + number + " не забронировано.");
        }
        this.passengerName = "";
    }

    @Override
    public String toString() {
        return String.format("Seat %2d [%s] - %s",
                number, seatClass, isBooked() ? ("BOOKED by " + passengerName) : "FREE");
    }

    /**
     * Для сохранения в CSV-подобный файл.
     */
    public String toDataLine() {
        return number + "|" + seatClass + "|" + (passengerName == null ? "" : passengerName);
    }

    public static Seat fromDataLine(String line) throws BookingException {
        // line format: seatNumber|seatClass|passengerName
        String[] parts = line.split("\\|", -1);
        if (parts.length < 2) throw new BookingException("Неверный формат данных: " + line);
        try {
            int number = Integer.parseInt(parts[0]);
            SeatClass sc = SeatClass.valueOf(parts[1]);
            Seat s = new Seat(number, sc);
            if (parts.length >= 3 && !parts[2].isBlank()) {
                s.passengerName = parts[2];
            }
            return s;
        } catch (Exception e) {
            throw new BookingException("Ошибка при чтении данных: " + e.getMessage());
        }
    }
}
