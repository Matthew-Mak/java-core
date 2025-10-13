package lessons.lesson06;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import lessons.lesson06.model.*;
import lessons.lesson06.service.*;
import lessons.lesson06.exceptions.*;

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
                if (loaded.size() == TOTAL_SEATS) {
                    airplane = new Airplane(TOTAL_SEATS);
                    airplane.loadSeats(loaded);
                    System.out.println("Загружено состояние мест из " + DATA_FILE);
                } else {
                    // если файл имеет некорректный размер - реинициализация
                    System.out.println("Файл данных найден, но содержит " + loaded.size() + " записей (требуется " + TOTAL_SEATS + "). Инициализация по умолчанию.");
                    airplane = new Airplane(TOTAL_SEATS);
                    persistence.save(airplane.toList());
                }
            } else {
                airplane = new Airplane(TOTAL_SEATS);
                persistence.save(airplane.toList());
                System.out.println("Создан файл данных " + DATA_FILE);
            }
        } catch (IOException | BookingException e) {
            System.out.println("Ошибка при загрузке данных: " + e.getMessage());
            System.out.println("Продолжаем с пустым самолётом.");
            airplane = new Airplane(TOTAL_SEATS);
        }

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Выберите опцию: ");
            String opt = scanner.nextLine().trim();
            try {
                switch (opt) {
                    case "1" -> System.out.println(airplane.viewAllSeatsCompact());
                    case "2" -> handleBooking(scanner, airplane);
                    case "3" -> handleCancel(scanner, airplane);
                    case "4" -> handleInfo(scanner, airplane);
                    case "5" -> {
                        persistence.save(airplane.toList());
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

    private static void handleBooking(Scanner scanner, Airplane airplane) throws BookingException, IOException {
        System.out.print("Введите номер места (1-" + Main.TOTAL_SEATS + "): ");
        String numStr = scanner.nextLine().trim();
        int num = parseIntChecked(numStr);
        Seat s = airplane.getSeat(num);
        if (s == null) throw new BookingException("Место с таким номером не существует.");

        System.out.println("Вы выбрали: " + s.getNumber() + " (" + s.getSeatClass() + "), текущее состояние: " + (s.isBooked() ? "занято" : "свободно"));
        if (s.isBooked()) throw new BookingException("Место уже занято: " + s.getPassengerName());

        System.out.print("Введите ФИО пассажира: ");
        String fio = scanner.nextLine().trim();
        airplane.bookSeat(num, fio);
        System.out.println("Место " + num + " успешно забронировано для " + fio + ".");

        // немедленное сохранение
        new Persistence(DATA_FILE).save(airplane.toList());
    }

    private static void handleCancel(Scanner scanner, Airplane airplane) throws BookingException, IOException {
        System.out.print("Введите номер места для отмены бронирования: ");
        String numStr = scanner.nextLine().trim();
        int num = parseIntChecked(numStr);
        Seat s = airplane.getSeat(num);
        if (s == null) throw new BookingException("Место с таким номером не существует.");
        if (!s.isBooked()) throw new BookingException("Место не забронировано.");
        System.out.println("Текущее бронирование: " + s.getPassengerName());
        System.out.print("Подтвердите отмену (y/N): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if (confirm.equals("y") || confirm.equals("yes")) {
            airplane.cancelBooking(num);
            System.out.println("Бронирование места с номером " + num + " удалено.");
            new Persistence(DATA_FILE).save(airplane.toList());
        } else {
            System.out.println("Отмена операции.");
        }
    }

    private static void handleInfo(Scanner scanner, Airplane airplane) throws BookingException {
        System.out.print("Введите номер места: ");
        String numStr = scanner.nextLine().trim();
        int num = parseIntChecked(numStr);
        System.out.println(airplane.viewSeatInfo(num));
    }

    private static int parseIntChecked(String s) throws BookingException {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new BookingException("Ожидалось целое число. Введено: " + s);
        }
    }
}
