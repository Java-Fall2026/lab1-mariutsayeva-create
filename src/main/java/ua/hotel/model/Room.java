package ua.hotel;

public record Room(
        int roomNumber,
        RoomType type,
        double pricePerNight
) implements Comparable<Room> {

    @Override
    public int compareTo(Room other) {
        int result = Integer.compare(roomNumber, other.roomNumber);
        if (result != 0) return result;

        result = type.compareTo(other.type);
        if (result != 0) return result;

        return Double.compare(pricePerNight, other.pricePerNight);
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }
}
