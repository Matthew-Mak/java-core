package lessons.lesson06.enums;

public enum SeatClass {
    FIRST,
    BUSINESS,
    ECONOMY;

    public static SeatClass ofSeatNumber(int number) {
        if (number >= 1 && number <= 4) return FIRST;
        if (number >= 5 && number <= 12) return BUSINESS;
        return ECONOMY;
    }
}