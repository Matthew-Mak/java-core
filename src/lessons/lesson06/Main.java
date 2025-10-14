package lessons.lesson06;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import lessons.lesson06.model.Seat;
import lessons.lesson06.enums.SeatStatus;
import lessons.lesson06.service.Airplane;
import lessons.lesson06.service.Persistence;
import lessons.lesson06.exceptions.BookingException;

public class Main {
    private static final String DATA_FILE = "seats.csv";
    private static final int TOTAL_SEATS = 30;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Airplane airplane;
        Persistence persistence = new Persistence(DATA_FILE);

        // загрузка/инициализация
        try {
            if (persistence.exists()) {
                List<Seat> loaded = persistence.load();
                LocalDate flightDate = persistence.getLoadedFlightDate();
                if (loaded.size() == TOTAL_SEATS) {
                    airplane = new Airplane(TOTAL_SEATS, flightDate);
                    airplane.loadSeats(loaded);
                    System.out.println("Загружено состояние мест из " + DATA_FILE +
                            " (flight date: " + (flightDate == null ? "N/A" : flightDate) + ")");
                } else {
                    // если файл имеет некорректный размер - реинициализация
                    System.out.println("Файл данных найден, но содержит " + loaded.size() + " записей (требуется " + TOTAL_SEATS + "). Инициализация по умолчанию.");
                    LocalDate date = askFlightDate(scanner);
                    airplane = new Airplane(TOTAL_SEATS, date);
                    persistence.save(airplane.toList(), airplane.getFlightDate());
                    System.out.println("Инициализировано и сохранено новое состояние с датой рейса " + airplane.getFlightDate());
                }
            } else {
                LocalDate date = askFlightDate(scanner);
                airplane = new Airplane(TOTAL_SEATS, date);
                persistence.save(airplane.toList(), airplane.getFlightDate());
                System.out.println("Создан файл данных " + DATA_FILE + " с датой рейса " + date);
            }
        } catch (IOException | BookingException e) {
            System.out.println("Ошибка при загрузке данных: " + e.getMessage());
            System.out.println("Продолжаем с пустым самолётом (flight date = today).");
            airplane = new Airplane(TOTAL_SEATS, LocalDate.now());
        }

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Выберите опцию: ");
            String opt = scanner.nextLine().trim();
            try {
                switch (opt) {
                    case "1" -> System.out.println(airplane.viewAllSeatsCompact());
                    case "2" -> handleBooking(scanner, airplane, persistence);
                    case "3" -> handleCancel(scanner, airplane, persistence);
                    case "4" -> handleInfo(scanner, airplane, persistence);
                    case "5" -> {
                        persistence.save(airplane.toList(), airplane.getFlightDate());
                        System.out.println("Состояние сохранено в " + DATA_FILE + ". Выход.");
                        running = false;
                    }
                    default -> System.out.println("Неверная опция. Попробуйте снова.");
                }
            } catch (BookingException | IOException be) {
                System.out.println("Ошибка: " + be.getMessage());
            } catch (Exception ex) {
                System.out.println("Произошла неожиданная ошибка: " + ex.getMessage());
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== Система Регистрации Авиабилетов ===");
        System.out.println("1. Показать все места");
        System.out.println("2. Забронировать место");
        System.out.println("3. Снять бронь");
        System.out.println("4. Информация о брони по номеру места");
        System.out.println("5. Сохранить и выйти");
    }

    private static LocalDate askFlightDate(Scanner scanner) {
        System.out.print("Введите дату вылета (YYYY-MM-DD) или Enter для завтрашней даты: ");
        String ds = scanner.nextLine().trim();
        if (ds.isBlank()) return LocalDate.now().plusDays(1);
        try {
            return LocalDate.parse(ds);
        } catch (Exception e) {
            System.out.println("Неверный формат даты, используем завтрашнюю.");
            return LocalDate.now().plusDays(1);
        }
    }

    private static void handleBooking(Scanner scanner, Airplane airplane, Persistence persistence) throws BookingException, IOException {
        System.out.print("Введите номер места (1-" + Main.TOTAL_SEATS + "): ");
        String numStr = scanner.nextLine().trim();
        int num = parseIntChecked(numStr);
        Seat s = airplane.getSeat(num);
        if (s == null) throw new BookingException("Место с таким номером не существует.");

        System.out.println("Вы выбрали: " + s.getNumber() + " (" + s.getSeatClass() + "), текущее состояние: " + s.getStatus());
        if (s.getStatus() != SeatStatus.FREE) throw new BookingException("Место не свободно: статус = " + s.getStatus());

        System.out.print("Введите ФИО пассажира: ");
        String fio = scanner.nextLine().trim();
        airplane.bookSeat(num, fio);
        System.out.println("Место " + num + " успешно забронировано для " + fio + ". Бронь действительна " + Airplane.EXPIRATION_MINUTES + " минут.");

        // немедленное сохранение
        persistence.save(airplane.toList(), airplane.getFlightDate());
    }

    private static void handleCancel(Scanner scanner, Airplane airplane, Persistence persistence) throws BookingException, IOException {
        System.out.print("Введите номер места для отмены бронирования: ");
        String numStr = scanner.nextLine().trim();
        int num = parseIntChecked(numStr);
        Seat s = airplane.getSeat(num);
        if (s == null) throw new BookingException("Место с таким номером не существует.");
        if (s.getStatus() == SeatStatus.FREE) throw new BookingException("Место не забронировано.");
        System.out.println("Текущее бронирование: " + s.getPassengerName() + " (статус: " + s.getStatus() + ")");
        System.out.print("Подтвердите отмену (y/N): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if (confirm.equals("y") || confirm.equals("yes")) {
            airplane.cancelBooking(num);
            System.out.println("Бронирование места с номером " + num + " удалено.");
            persistence.save(airplane.toList(), airplane.getFlightDate());
        } else {
            System.out.println("Отмена операции.");
        }
    }

    private static void handleInfo(Scanner scanner, Airplane airplane, Persistence persistence) throws BookingException, IOException {
        System.out.print("Введите номер места: ");
        String numStr = scanner.nextLine().trim();
        int num = parseIntChecked(numStr);
        // здесь происходит чистка забронированных мест которые просрочились
        System.out.println(airplane.viewSeatInfo(num));
        // после возможного сброса броней сохраняем состояние
        persistence.save(airplane.toList(), airplane.getFlightDate());
    }

    private static int parseIntChecked(String s) throws BookingException {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new BookingException("Ожидалось целое число. Введено: " + s);
        }
    }
}
