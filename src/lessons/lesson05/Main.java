package lessons.lesson05;

import lessons.lesson05.enums.GradeType;
import lessons.lesson05.model.*;
import lessons.lesson05.service.LearningCenter;
import lessons.lesson05.service.ReportGenerator;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws Exception {
        LearningCenter lc = new LearningCenter();

        Teacher t = new Teacher(1, "Кальцит Р.А.", "k@gmail.com", "+998999999999", "Математика", 300);
        Student s1 = new Student(11, "Розмонтис Р.А.", "r@gmail.com", "+998999999998", "A1", 2);
        Student s2 = new Student(12, "Сенсебо Х.Н.", "s@gmail.com", "+998999999997", "A1", 2);

        lc.registerTeacher(t);
        lc.registerStudent(s1);
        lc.registerStudent(s2);

        Course course = lc.createCourse(10, "Алгебра", "Базовый курс алгебры", t);

        lc.enrollStudentToCourse(course.getId(), s1.getId());
        lc.enrollStudentToCourse(course.getId(), s2.getId());

        lc.recordAttendance(course.getId(), LocalDate.of(2025, 10, 1), s1.getId(), true);
        lc.recordAttendance(course.getId(), LocalDate.of(2025, 10, 1), s2.getId(), false);

        course.addGrade(new Grade(s1.getId(), GradeType.EXAM, 88.5, LocalDate.now(), "Хороший студент"));
        course.addGrade(new Grade(s2.getId(), GradeType.EXAM, 74.0, LocalDate.now(), "Требуется больше практики"));

        System.out.println(ReportGenerator.courseSummary(course));
        System.out.println(ReportGenerator.gradesSummary(course));
    }
}
