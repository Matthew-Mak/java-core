package lessons.lesson05.model;

public class Teacher extends  Person {
    private String subject;
    private double salary;

    public Teacher(int id, String fio, String email, String phone, String subject, double salary) {
        super(id, fio, email, phone);
        this.subject = subject;
        this.salary = salary;
    }

    public String getSubject() {return subject;}
    public void setSubject(String subject) {this.subject = subject;}
    public double getSalary() {return salary;}
    public void setSalary(double salary) {this.salary = salary;}

    @Override
    public String getInfo() {
        return String.format(
            "ФИО Учителя: %s (ID: %d)%nПредмет: %s%nПочта: %s%nТелефон: %s%nЗарплата: %.2f",
            getFio(), getId(), subject, getEmail(), getPhone(), salary
        );
    }

    @Override
    public String toString() {
        return "ФИО Учителя: " + getFio() + " - " + subject;
    }
}
