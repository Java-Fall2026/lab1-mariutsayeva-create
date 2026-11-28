
package ua.hotel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.hotel.model.Room;
import ua.hotel.util.RoomLoader;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        // Scenario 1: Read rooms from CSV
        try {
            List<Room> rooms = RoomLoader.loadRooms(Path.of("data/rooms.csv"));

            log.info("Successfully loaded {} valid rooms", rooms.size());
            rooms.forEach(System.out::println);

        } catch (IOException e) {
            log.error("Could not read rooms.csv", e);
        }

        // Scenario 2: Handle a missing file
        try {
            RoomLoader.loadRooms(Path.of("data/missing-rooms.csv"));
        } catch (IOException e) {
            log.error("Missing file handled", e);
        }

        // Scenario 3: Continue application after an error
        log.info("Application continues running");

        // Scenario 4: Finish execution
        log.info("Program finished");
    }
}
