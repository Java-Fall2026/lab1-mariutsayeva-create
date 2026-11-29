
package ua.hotel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.common.SortOrder;

import static org.junit.jupiter.api.Assertions.*;

class RoomRepositoryTest {

    private RoomRepository repository;

    @BeforeEach
    void setUp() {
        repository = new RoomRepository();
        repository.add(new Room(103, RoomType.SUITE, 3000));
        repository.add(new Room(101, RoomType.SINGLE, 800));
        repository.add(new Room(102, RoomType.DOUBLE, 1500));
        repository.add(new Room(104, RoomType.SINGLE, 900));
    }

    @Test
    void shouldAddRoom() {
        assertEquals(4, repository.getAll().size());
    }

    @Test
    void shouldRejectDuplicateRoomNumber() {
        assertFalse(repository.add(
                new Room(101, RoomType.DELUXE, 2500)));
    }

    @Test
    void shouldFindRoomsByType() {
        assertEquals(2,
                repository.findByTypeName("SINGLE").size());
    }

    @Test
    void shouldFindRoomsByPriceRange() {
        assertEquals(2,
                repository.findByPriceRange(800, 1000).size());
    }

    @Test
    void shouldSortRoomsAscendingByPrice() {
        assertEquals(800,
                repository.sortByPrice(SortOrder.ASC)
                        .get(0).pricePerNight());
    }

    @Test
    void shouldSortRoomsDescendingByPrice() {
        assertEquals(3000,
                repository.sortByPrice(SortOrder.DESC)
                        .get(0).pricePerNight());
    }

    @Test
    void shouldGroupRoomsByType() {
        assertEquals(2,
                repository.groupByType().get(RoomType.SINGLE).size());
    }

    @Test
    void shouldCountRoomsByType() {
        assertEquals(2,
                repository.countByType().get(RoomType.SINGLE));
    }

    @Test
    void shouldCalculateAveragePrice() {
        assertEquals(1550, repository.averagePrice(), 0.01);
    }

    @Test
    void shouldCalculateMaximumPrice() {
        assertEquals(3000, repository.maximumPrice(), 0.01);
    }
}
