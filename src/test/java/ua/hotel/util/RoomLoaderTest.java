
package ua.hotel.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ua.hotel.model.Room;
import ua.hotel.model.RoomType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RoomLoaderTest {

    @TempDir
    Path tempDir;

    @Test
    void loadsValidRooms() throws IOException {
        Path file = createCsv(
                "roomNumber,type,pricePerNight",
                "101,SINGLE,850.0",
                "102,DELUXE,2400.0"
        );

        List<Room> rooms = RoomLoader.loadRooms(file);

        assertEquals(2, rooms.size());
    }

    @Test
    void loadsCorrectRoomNumber() throws IOException {
        Path file = createCsv(
                "roomNumber,type,pricePerNight",
                "101,SINGLE,850.0"
        );

        List<Room> rooms = RoomLoader.loadRooms(file);

        assertEquals(101, rooms.get(0).roomNumber());
    }

    @Test
    void loadsCorrectRoomType() throws IOException {
        Path file = createCsv(
                "roomNumber,type,pricePerNight",
                "102,DELUXE,2400.0"
        );

        List<Room> rooms = RoomLoader.loadRooms(file);

        assertEquals(RoomType.DELUXE, rooms.get(0).type());
    }

    @Test
    void skipsInvalidRoomType() throws IOException {
        Path file = createCsv(
                "roomNumber,type,pricePerNight",
                "101,UNKNOWN,850.0",
                "102,SINGLE,900.0"
        );

        List<Room> rooms = RoomLoader.loadRooms(file);

        assertEquals(1, rooms.size());
        assertEquals(102, rooms.get(0).roomNumber());
    }

    @Test
    void skipsInvalidPrice() throws IOException {
        Path file = createCsv(
                "roomNumber,type,pricePerNight",
                "101,SINGLE,abc",
                "102,DELUXE,900.0"
        );

        List<Room> rooms = RoomLoader.loadRooms(file);

        assertEquals(1, rooms.size());
    }

    @Test
    void skipsInvalidColumnCount() throws IOException {
        Path file = createCsv(
                "roomNumber,type,pricePerNight",
                "101,SINGLE",
                "102,DELUXE,900.0"
        );

        List<Room> rooms = RoomLoader.loadRooms(file);

        assertEquals(1, rooms.size());
    }

    private Path createCsv(String... lines) throws IOException {
        Path file = tempDir.resolve("rooms.csv");
        Files.write(file, List.of(lines));
        return file;
    }
}
