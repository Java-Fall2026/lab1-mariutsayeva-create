
package ua.hotel;

import ua.common.GenericRepository;
import ua.common.SortOrder;
import ua.hotel.model.Booking;
import ua.hotel.model.HotelPayment;
import ua.hotel.model.BookingStatus;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // Guests repository
        GuestRepository guestRepository = new GuestRepository();

        Guest guest1 = new Guest(
                "AB123456", "Ivan", "Petrenko",
                LocalDate.of(1995, 5, 10)
        );

        Guest guest2 = new Guest(
                "CD654321", "Anna", "Shevchenko",
                LocalDate.of(1998, 8, 20)
        );

        Guest guest3 = new Guest(
                "EF987654", "Maria", "Kovalenko",
                LocalDate.of(2000, 3, 15)
        );

        guestRepository.add(guest1);
        guestRepository.add(guest2);
        guestRepository.add(guest3);

        // Duplicate demonstration
        guestRepository.add(guest1);

        System.out.println("All guests: " + guestRepository.getAll());
        System.out.println("Search by name: "
                + guestRepository.findByNamePart("Anna"));
        System.out.println("Guests sorted by name: "
                + guestRepository.sortByName(SortOrder.ASC));
        System.out.println("Guests grouped by surname: "
                + guestRepository.groupByLastName());
        System.out.println("Guests by birth year: "
                + guestRepository.countByBirthYear());
        System.out.println("Total guests: "
                + guestRepository.totalGuests());

        // Rooms repository
        RoomRepository roomRepository = new RoomRepository();

        Room room1 = new Room(101, RoomType.SINGLE, 850.0);
        Room room2 = new Room(102, RoomType.DELUXE, 2400.0);
        Room room3 = new Room(103, RoomType.DOUBLE, 1500.0);

        roomRepository.add(room1);
        roomRepository.add(room2);
        roomRepository.add(room3);

        System.out.println("\nAll rooms: " + roomRepository.getAll());
        System.out.println("Rooms by price: "
                + roomRepository.findByPriceRange(800, 1600));
        System.out.println("Rooms sorted by price: "
                + roomRepository.sortByPrice(SortOrder.ASC));
        System.out.println("Rooms grouped by type: "
                + roomRepository.groupByType());
        System.out.println("Room counts by type: "
                + roomRepository.countByType());
        System.out.println("Average room price: "
                + roomRepository.averagePrice());
        System.out.println("Maximum room price: "
                + roomRepository.maximumPrice());

        // Bookings repository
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

        System.out.println("\nBookings: "
                + bookingRepository.getAll());

        // Payments repository
        GenericRepository<HotelPayment> paymentRepository =
                new GenericRepository<>(HotelPayment::paymentId);

        HotelPayment payment1 = new HotelPayment(
                "P001",
                booking1,
                3400.0,
                LocalDate.of(2026, 12, 1)
        );

        paymentRepository.add(payment1);

        System.out.println("\nPayments: "
                + paymentRepository.getAll());

        // Removal demonstration
        guestRepository.removeByIdentity("CD654321");

        System.out.println("Guests after removal: "
                + guestRepository.getAll());
    }
}
