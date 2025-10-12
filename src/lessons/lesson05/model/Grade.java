package lessons.lesson05.model;

import lessons.lesson05.enums.GradeType;
import java.time.LocalDate;
import java.util.Objects;


public class Grade {
    private final int studentId;
    private final GradeType type;
    private final double value;
    private final LocalDate date;
    private final String comment;

    public Grade(int studentId, GradeType type, double value, LocalDate date, String comment) {
        this.studentId = studentId;
        this.type = Objects.requireNonNull(type);
        this.value = value;
        this.date = Objects.requireNonNull(date);
        this.comment = comment;
    }

    public int getStudentId() {return studentId;}
    public GradeType getType() {return type;}
    public double getValue() {return value;}
    public LocalDate getDate() {return date;}
    public String getComment() {return comment;}

    @Override
    public String toString() {
        return "Оценка{" +
            "ID Студента = " + studentId +
            ", Тип = " + type +
            ", Значение = " + value +
            ", Дата = " + date +
            ", Комментарий = " + comment +
            '}';
    }
}
