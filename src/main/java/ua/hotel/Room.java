
package ua.hotel;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record Room(
        @Positive(message = "Номер кімнати має бути додатним")
        int roomNumber,

        @NotNull(message = "Тип кімнати обов'язковий")
        RoomType type,

        @DecimalMin(value = "0.01", message = "Ціна за ніч має бути більшою за нуль")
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
