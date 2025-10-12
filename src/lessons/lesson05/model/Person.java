package lessons.lesson05.model;

public abstract class Person {
    private int id;
    private String fio;
    private String email;
    private String phone;

    public Person(int id, String fio, String email, String phone) {
        this.id = id;
        this.fio = fio;
        this.email = email;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }
    public String getFio() {
        return fio;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setFio(String fio) {
        this.fio = fio;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public abstract String getInfo();


    @Override
    public String toString() {
        return getFio() + " (ID: " + id + ")";
    }
}
