package ua.hotel;

import ua.common.GenericRepository;
import ua.common.SortOrder;

import java.util.Comparator;
import java.util.List;

public class RoomRepository extends GenericRepository<Room> {

    public RoomRepository() {
        super(Room::roomNumber);
    }

    public List<Room> findByType(RoomType type) {
        return findBy(room -> room.type() == type);
    }

    public List<Room> sortByPrice(SortOrder order) {
        return getSorted(
                Comparator.comparingDouble(Room::pricePerNight),
                order
        );
    }

    public List<Room> sortByRoomNumber(SortOrder order) {
        return getSortedNatural(order);
    }
}
