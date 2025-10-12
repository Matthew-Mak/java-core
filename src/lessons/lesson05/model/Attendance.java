package lessons.lesson05.model;

import java.time.LocalDate;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Attendance {
    private final LocalDate date;
    private final Map<Integer, Boolean> presence = new HashMap<>();

    public Attendance(LocalDate date) {
        this.date = Objects.requireNonNull(date);
    }

    public LocalDate getDate() {
        return date;
    }

    public void markPresent(Student student) {
        presence.put(student.getId(), true);
    }

    public void markAbsent(Student student) {
        presence.put(student.getId(), false);
    }

    public void setPresence(Student student, boolean isPresent) {
        presence.put(student.getId(), isPresent);
    }

    public Boolean isPresent(Student student) {
        return presence.get(student.getId());
    }

    public Map<Integer, Boolean> getPresenceSnapshot() {
        return Collections.unmodifiableMap(presence);
    }

    @Override
    public String toString() {
        return "Посещаемость {" + "Дата=" + date + ", Присутствие=" + presence + '}';
    }
}