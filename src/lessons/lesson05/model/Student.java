package lessons.lesson05.model;

public class Student extends Person {
    private String group;
    private int course; // Условно Первый, Второй и тд

    public Student(int id, String fio, String email, String phone, String group, int course) {
        super(id, fio, email, phone);
        this.group = group;
        this.course = course;
    }

    public String getGroup() {return group;}
    public void setGroup(String group) {this.group = group;}
    public int getCourse() {return course;}
    public void setCourse(int course) {this.course = course;}

    @Override
    public String getInfo() {
        return String.format(
            "ФИО Студента: %s (ID: %d)%nГруппа: %s%nКурс обучения: %d%nПочта: %s%nТелефон: %s",
            getFio(), getId(), group, course, getEmail(), getPhone()
        );
    }

    @Override
    public String toString() {
        return "Студент: " + getFio() + " - " + group + " На курсе:" + course + '.';
    }
}
