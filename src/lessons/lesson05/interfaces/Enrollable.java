package lessons.lesson05.interfaces;

import lessons.lesson05.model.Student;

public interface Enrollable {
    void enroll(Student student) throws Exception; // Выводит ошибку если студент = null
    void unenroll(Student student) throws Exception;
}