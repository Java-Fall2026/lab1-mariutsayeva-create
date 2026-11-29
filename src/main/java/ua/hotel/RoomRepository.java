
package ua.hotel;

import ua.hotel.model.Room;
import ua.hotel.RoomType;

import ua.common.GenericRepository;
import ua.common.SortOrder;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class RoomRepository extends GenericRepository<Room> {

    public RoomRepository() {
        super("rooms", Room::roomNumber);
    }

    // Пошук за точним або частковим збігом тексту
    public List<Room> findByTypeName(String text) {
        return findBy(room ->
                room.type().name().toLowerCase()
                        .contains(text.toLowerCase()));
    }

    // Пошук за діапазоном ціни
    public List<Room> findByPriceRange(double min, double max) {
        return findBy(room ->
                room.pricePerNight() >= min
                        && room.pricePerNight() <= max);
    }

    // Пошук за двома умовами одночасно
    public List<Room> findByTypeAndMaxPrice(
            RoomType type, double maxPrice) {
        return findBy(room ->
                room.type() == type
                        && room.pricePerNight() <= maxPrice);
    }

    // Сортування за ціною
    public List<Room> sortByPrice(SortOrder order) {
        Comparator<Room> comparator =
                Comparator.comparingDouble(Room::pricePerNight)
                        .thenComparing(Room::roomNumber);

        if (order == SortOrder.DESC) {
            comparator = comparator.reversed();
        }

        return findAllSorted(comparator);
    }

    // Багаторівневе сортування за типом і ціною
    public List<Room> sortByTypeAndPrice(SortOrder order) {
        Comparator<Room> comparator =
                Comparator.comparing(Room::type)
                        .thenComparingDouble(Room::pricePerNight);

        if (order == SortOrder.DESC) {
            comparator = comparator.reversed();
        }

        return findAllSorted(comparator);
    }

    // Сортування за природним порядком
    public List<Room> sortByRoomNumber(SortOrder order) {
        return findAllSortedByIdentity(order);
    }

    // Групування кімнат за типом
    public Map<RoomType, List<Room>> groupByType() {
        return groupBy(Room::type);
    }

    // Підрахунок кімнат кожного типу
    public Map<RoomType, Long> countByType() {
        return countBy(Room::type);
    }

    // Середня ціна кімнати
    public double averagePrice() {
        return stream()
                .mapToDouble(Room::pricePerNight)
                .average()
                .orElse(0.0);
    }

    // Максимальна ціна
    public double maximumPrice() {
        return stream()
                .mapToDouble(Room::pricePerNight)
                .max()
                .orElse(0.0);
    }
}
