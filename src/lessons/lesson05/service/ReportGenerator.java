package lessons.lesson05.service;

import lessons.lesson05.interfaces.Reportable;
import lessons.lesson05.model.Course;
import lessons.lesson05.model.Grade;

import java.util.Map;

public class ReportGenerator {
    public static String courseSummary(Course course) {
        return course.generateReport();
    }

    public static String gradesSummary(Course course) {
        StringBuilder sb = new StringBuilder();
        sb.append("Сводка по оценкам за курс ").append(course.getTitle()).append("\n");
        for (Map.Entry<Integer, Double> e : course.averageAllStudents().entrySet()) {
            sb.append("ID Студента ").append(e.getKey()).append(": среднее значение=").append(String.format("%.2f", e.getValue())).append("\n");
        }
        return sb.toString();
    }

    public static String report(Reportable r) {
        return r.generateReport();
    }
}