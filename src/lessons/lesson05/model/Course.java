package lessons.lesson05.model;

import lessons.lesson05.interfaces.Enrollable;
import lessons.lesson05.interfaces.Gradable;
import lessons.lesson05.interfaces.Reportable;
import lessons.lesson05.exceptions.EnrollmentException;
import lessons.lesson05.exceptions.GradeException;
import lessons.lesson05.enums.GradeType;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Course implements Enrollable, Gradable, Reportable {
    private final int id;
    private String title;
    private String description;
    private Teacher teacher;
    private final Map<Integer, Student> students = new LinkedHashMap<>(); // id -> student
    private final List<Attendance> attendanceRecords = new ArrayList<>();
    private final List<Grade> grades = new ArrayList<>();

    public Course(int id, String title, String description, Teacher teacher) {
        this.id = id;
        this.title = Objects.requireNonNull(title);
        this.description = description;
        this.teacher = teacher;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = Objects.requireNonNull(title); }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }

    public Collection<Student> getStudents() {
        return Collections.unmodifiableCollection(students.values());
    }

    public List<Attendance> getAttendanceRecords() {
        return Collections.unmodifiableList(attendanceRecords);
    }

    public List<Grade> getGrades() {
        return Collections.unmodifiableList(grades);
    }

    // Enrollable
    @Override
    public void enroll(Student student) throws EnrollmentException {
        if (student == null) throw new EnrollmentException("Значение студента равно null");
        if (students.containsKey(student.getId())) {
            throw new EnrollmentException("Студент не включен в курс: " + student.getId());
        }
        students.put(student.getId(), student);
    }

    @Override
    public void unenroll(Student student) throws EnrollmentException {
        if (student == null) throw new EnrollmentException("Значение студента равно null");
        if (!students.containsKey(student.getId())) {
            throw new EnrollmentException("Student not enrolled: " + student.getId());
        }
        students.remove(student.getId());
    }

    // Gradable
    @Override
    public void addGrade(Grade grade) throws GradeException {
        if (grade == null) throw new GradeException("Значение оценки равно null");
        if (!students.containsKey(grade.getStudentId())) {
            throw new GradeException("Студент с ID " + grade.getStudentId() + " не включен в данный курс");
        }
        grades.add(grade);
    }

    // Attendance
    public Attendance createAttendance(LocalDate date) {
        Attendance att = new Attendance(date);
        attendanceRecords.add(att);
        return att;
    }

    public void recordAttendanceForStudent(LocalDate date, Student student, boolean present) throws EnrollmentException {
        if (!students.containsKey(student.getId())) throw new EnrollmentException("Студент не включен в курс");
        // ищет и создаёт посещаемость по дате
        Attendance att = attendanceRecords.stream()
            .filter(a -> a.getDate().equals(date))
            .findFirst()
            .orElseGet(() -> {
                Attendance n = new Attendance(date);
                attendanceRecords.add(n);
                return n;
            });
        att.setPresence(student, present);
    }

    public double averageForStudent(int studentId) {
        return grades.stream()
            .filter(g -> g.getStudentId() == studentId)
            .mapToDouble(Grade::getValue)
            .average()
            .orElse(Double.NaN);
    }

    public Map<Integer, Double> averageAllStudents() {
        Map<Integer, List<Grade>> grouped = grades.stream().collect(Collectors.groupingBy(Grade::getStudentId));
        Map<Integer, Double> result = new HashMap<>();
        for (Map.Entry<Integer, List<Grade>> e : grouped.entrySet()) {
            double avg = e.getValue().stream().mapToDouble(Grade::getValue).average().orElse(Double.NaN);
            result.put(e.getKey(), avg);
        }
        return result;
    }

    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("Курс: ").append(title).append(" (ID: ").append(id).append(")\n");
        sb.append("Учитель: ").append(teacher != null ? teacher.getFio() : "N/A").append("\n");
        sb.append("Студент (").append(students.size()).append("):\n");
        students.values().forEach(s -> sb.append(" - ").append(s.getFio()).append(" [ID=").append(s.getId()).append("]\n"));
        sb.append("Запись посещаемости: ").append(attendanceRecords.size()).append("\n");
        sb.append("Оценки: ").append(grades.size()).append("\n");
        return sb.toString();
    }

    @Override
    public String toString() {
        return "Курс{" + "ID=" + id + ", название='" + title + '\'' + '}';
    }
}