

package ua.hotel;

import ua.common.GenericRepository;
import ua.hotel.model.*;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // Repository for Guests
        GenericRepository<Guest> guestRepository =
                new GenericRepository<>(Guest::passportNumber);

        Guest guest1 = new Guest(
                "AB123456", "Ivan", "Petrenko",
                LocalDate.of(1995, 5, 10)
        );

        Guest guest2 = new Guest(
                "CD654321", "Anna", "Shevchenko",
                LocalDate.of(1998, 8, 20)
        );

        guestRepository.add(guest1);
        guestRepository.add(guest2);

        // Demonstrate duplicate
        guestRepository.add(guest1);

        System.out.println("Guests: " + guestRepository.getAll());
        System.out.println("Found guest: "
                + guestRepository.findByIdentity("AB123456"));

        // Repository for Rooms
        GenericRepository<Room> roomRepository =
                new GenericRepository<>(Room::roomNumber);

        Room room1 = new Room(101, RoomType.SINGLE, 850.0);
        Room room2 = new Room(102, RoomType.DELUXE, 2400.0);

        roomRepository.add(room1);
        roomRepository.add(room2);

        System.out.println("Rooms: " + roomRepository.getAll());

        // Repository for Bookings
        GenericRepository<Booking> bookingRepository =
                new GenericRepository<>(Booking::bookingId);

        Booking booking1 = new Booking(
                "B001",
                guest1,
                room1,
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2026, 12, 5),
                BookingStatus.CONFIRMED
        );

        bookingRepository.add(booking1);

        System.out.println("Bookings: " + bookingRepository.getAll());

        // Repository for Payments
        GenericRepository<HotelPayment> paymentRepository =
                new GenericRepository<>(HotelPayment::paymentId);

        HotelPayment payment1 = new HotelPayment(
                "P001",
                booking1,
                3400.0,
                LocalDate.of(2026, 12, 1)
        );

        paymentRepository.add(payment1);

        System.out.println("Payments: " + paymentRepository.getAll());

        // Demonstrate removal
        guestRepository.removeByIdentity("CD654321");

        System.out.println("Guests after removal: "
                + guestRepository.getAll());
    }
}
