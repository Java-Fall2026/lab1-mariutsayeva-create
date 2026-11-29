package ua.hotel;

public record Room(
        int roomNumber,
        RoomType type,
        double pricePerNight
) implements Comparable<Room> {

    @Override
    public int compareTo(Room other) {
        return Integer.compare(this.roomNumber, other.roomNumber);
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }
}
