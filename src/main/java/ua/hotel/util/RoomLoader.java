package ua.hotel.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.hotel.InvalidDataException;
import ua.hotel.model.Room;
import ua.hotel.model.RoomType;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class RoomLoader {

    private static final Logger log =
            LoggerFactory.getLogger(RoomLoader.class);

    public static List<Room> loadRooms(Path path) throws IOException {
        List<Room> rooms = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            int lineNumber = 0;

            reader.readLine();
            lineNumber++;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                try {
                    String[] parts = line.split(",", -1);

                    if (parts.length != 3) {
                        throw new InvalidDataException(
                                "Invalid number of columns"
                        );
                    }

                    int roomNumber = Integer.parseInt(parts[0].trim());
                    RoomType type = RoomType.valueOf(parts[1].trim());
                    double price = Double.parseDouble(parts[2].trim());

                    rooms.add(new Room(roomNumber, type, price));

                } catch (IllegalArgumentException e) {
                    InvalidDataException exception =
                            new InvalidDataException(
                                    "Invalid data at line " + lineNumber, e
                            );

                    log.warn(exception.getMessage(), exception);
                } catch (InvalidDataException e) {
                    log.warn(
                            "Invalid data at line {}: {}",
                            lineNumber,
                            e.getMessage()
                    );
                }
            }
        } finally {
            log.info("Finished reading room data");
        }

        log.info("Loaded {} rooms", rooms.size());
        return rooms;
    }
}
