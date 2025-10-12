package lessons.lesson05.service;

import lessons.lesson05.exceptions.EnrollmentException;
import lessons.lesson05.exceptions.GradeException;
import lessons.lesson05.exceptions.NotFoundException;
import lessons.lesson05.model.Course;
import lessons.lesson05.model.Grade;
import lessons.lesson05.model.Student;
import lessons.lesson05.model.Teacher;

import java.time.LocalDate;
import java.util.*;

public class LearningCenter {
    private final Map<Integer, Course> courses = new HashMap<>();
    private final Map<Integer, Student> students = new HashMap<>();
    private final Map<Integer, Teacher> teachers = new HashMap<>();

    public Course createCourse(int id, String title, String description, Teacher teacher) {
        Course c = new Course(id, title, description, teacher);
        courses.put(id, c);
        if (teacher != null) teachers.put(teacher.getId(), teacher);
        return c;
    }

    public void registerStudent(Student s) {
        students.put(s.getId(), s);
    }

    public void registerTeacher(Teacher t) {
        teachers.put(t.getId(), t);
    }

    public Course getCourse(int courseId) throws NotFoundException {
        Course c = courses.get(courseId);
        if (c == null) throw new NotFoundException("Курс не найден: " + courseId);
        return c;
    }

    public void enrollStudentToCourse(int courseId, int studentId) throws Exception {
        Course c = getCourse(courseId);
        Student s = students.get(studentId);
        if (s == null) throw new NotFoundException("Студент не найден: " + studentId);
        c.enroll(s);
    }

    public void recordAttendance(int courseId, LocalDate date, int studentId, boolean present) throws Exception {
        Course c = getCourse(courseId);
        Student s = students.get(studentId);
        if (s == null) throw new NotFoundException("Студент не найден: " + studentId);
        c.recordAttendanceForStudent(date, s, present);
    }

    public void addGrade(int courseId, Grade grade) throws Exception {
        Course c = getCourse(courseId);
        // валидация студента на существование
        if (!students.containsKey(grade.getStudentId())) {
            throw new NotFoundException("Студент не найден: " + grade.getStudentId());
        }
        c.addGrade(grade);
    }

    public Collection<Course> listCourses() {
        return Collections.unmodifiableCollection(courses.values());
    }

    public Collection<Student> listStudents() {
        return Collections.unmodifiableCollection(students.values());
    }

    public Collection<Teacher> listTeachers() {
        return Collections.unmodifiableCollection(teachers.values());
    }
}