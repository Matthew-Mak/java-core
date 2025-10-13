package lessons.lesson06.service;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import lessons.lesson06.model.*;
import lessons.lesson06.exceptions.BookingException;


 //Файл для записи/чтения - seats.csv.
 //Формат сохранения - seatNumber|seatClass|passengerName

public class Persistence {
    private final Path path;

    public Persistence(String filename) {
        this.path = Paths.get(filename);
    }

    public boolean exists() {
        return Files.exists(path);
    }

    public void save(List<Seat> seats) throws IOException {
        try (BufferedWriter bw = Files.newBufferedWriter(path, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            for (Seat s : seats) {
                bw.write(s.toDataLine());
                bw.write("\n");
            }
        }
    }

    public List<Seat> load() throws IOException, BookingException {
        List<Seat> result = new ArrayList<>();
        if (!Files.exists(path)) return result;
        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                result.add(Seat.fromDataLine(line));
            }
        }
        return result;
    }
}