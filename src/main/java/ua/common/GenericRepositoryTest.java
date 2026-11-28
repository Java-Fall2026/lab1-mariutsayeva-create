
package ua.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.hotel.model.Guest;
import ua.hotel.model.Room;
import ua.hotel.model.RoomType;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GenericRepositoryTest {

    private GenericRepository<String> repository;

    @BeforeEach
    void setUp() {
        repository = new GenericRepository<>(String::toString);
    }

    @Test
    void shouldAddItem() {
        assertTrue(repository.add("Guest"));
        assertEquals(1, repository.getAll().size());
    }

    @Test
    void shouldNotAddDuplicate() {
        repository.add("Guest");

        assertFalse(repository.add("Guest"));
        assertEquals(1, repository.getAll().size());
    }

    @Test
    void shouldFindItemByIdentity() {
        repository.add("Guest");

        assertEquals(
                Optional.of("Guest"),
                repository.findByIdentity("Guest")
        );
    }

    @Test
    void shouldReturnEmptyWhenItemNotFound() {
        assertTrue(repository.findByIdentity("Unknown").isEmpty());
    }

    @Test
    void shouldRemoveItem() {
        repository.add("Guest");

        assertTrue(repository.removeByIdentity("Guest"));
        assertTrue(repository.getAll().isEmpty());
    }

    @Test
    void shouldReturnAllItems() {
        repository.add("Guest");
        repository.add("Room");

        assertEquals(List.of("Guest", "Room"), repository.getAll());
    }

    @Test
    void shouldWorkWithGuestObjects() {
        GenericRepository<Guest> guests =
                new GenericRepository<>(Guest::passportNumber);

        Guest guest = new Guest(
                "AB123456",
                "Ivan",
                "Petrenko",
                LocalDate.of(1995, 5, 10)
        );

        assertTrue(guests.add(guest));
        assertEquals(guest, guests.findByIdentity("AB123456").orElseThrow());
    }

    @Test
    void shouldRejectGuestWithDuplicatePassport() {
        GenericRepository<Guest> guests =
                new GenericRepository<>(Guest::passportNumber);

        Guest first = new Guest(
                "AB123456", "Ivan", "Petrenko",
                LocalDate.of(1995, 5, 10)
        );

        Guest second = new Guest(
                "AB123456", "Anna", "Shevchenko",
                LocalDate.of(1998, 8, 20)
        );

        assertTrue(guests.add(first));
        assertFalse(guests.add(second));
        assertEquals(1, guests.getAll().size());
    }

    @Test
    void shouldWorkWithRoomObjects() {
        GenericRepository<Room> rooms =
                new GenericRepository<>(Room::roomNumber);

        Room room = new Room(101, RoomType.SINGLE, 850.0);

        assertTrue(rooms.add(room));
        assertEquals(room, rooms.findByIdentity(101).orElseThrow());
    }

    @Test
    void shouldRemoveRoomByIdentity() {
        GenericRepository<Room> rooms =
                new GenericRepository<>(Room::roomNumber);

        rooms.add(new Room(101, RoomType.SINGLE, 850.0));

        assertTrue(rooms.removeByIdentity(101));
        assertTrue(rooms.getAll().isEmpty());
    }
}
