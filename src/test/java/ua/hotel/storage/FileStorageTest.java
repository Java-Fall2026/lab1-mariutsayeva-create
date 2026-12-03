
package ua.hotel.storage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ua.hotel.Guest;
import ua.hotel.Room;
import ua.hotel.RoomType;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FileStorageTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldSaveAndLoadGuestsAsJson() throws Exception {
        FileStorage<Guest> storage = new FileStorage<>(Guest.class);

        List<Guest> guests = List.of(
                new Guest(
                        "AA123456",
                        "Olena",
                        "Shevchenko",
                        LocalDate.of(1998, 4, 12)
                )
        );

        Path file = tempDir.resolve("guests.json");

        storage.save(file, guests);
        List<Guest> loaded = storage.load(file);

        assertEquals(guests, loaded);
    }

    @Test
    void shouldSaveAndLoadRoomsAsYaml() throws Exception {
        FileStorage<Room> storage = new FileStorage<>(Room.class);

        List<Room> rooms = List.of(
                new Room(101, RoomType.SINGLE, 850.0),
                new Room(102, RoomType.DOUBLE, 1200.0)
        );

        Path file = tempDir.resolve("rooms.yaml");

        storage.save(file, rooms);
        List<Room> loaded = storage.load(file);

        assertEquals(rooms, loaded);
    }
}
