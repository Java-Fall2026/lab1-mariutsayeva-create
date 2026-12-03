
package ua.hotel;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import ua.hotel.storage.AppConfig;
import ua.hotel.storage.DataLoader;
import ua.hotel.storage.FileStorage;
import ua.hotel.storage.LoadResult;

import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws Exception {

        AppConfig config = new AppConfig();

        try (ValidatorFactory factory =
                     Validation.buildDefaultValidatorFactory()) {

            Validator validator = factory.getValidator();

            // Завантаження гостей із JSON
            System.out.println("=== ЗАВАНТАЖЕННЯ ГОСТЕЙ ===");

            GuestRepository guestRepository = new GuestRepository();
            FileStorage<Guest> guestStorage =
                    new FileStorage<>(Guest.class);

            DataLoader<Guest> guestLoader = new DataLoader<>(
                    guestStorage,
                    guestRepository,
                    validator,
                    Path.of(config.getGuestsFile())
            );

            LoadResult guestResult = guestLoader.load();
            guestResult.printSummary();

            System.out.println("Гості в репозиторії:");
            guestRepository.getAll().forEach(System.out::println);

            // Завантаження кімнат із YAML
            System.out.println("\n=== ЗАВАНТАЖЕННЯ КІМНАТ ===");

            RoomRepository roomRepository = new RoomRepository();
            FileStorage<Room> roomStorage =
                    new FileStorage<>(Room.class);

            DataLoader<Room> roomLoader = new DataLoader<>(
                    roomStorage,
                    roomRepository,
                    validator,
                    Path.of(config.getRoomsFile())
            );

            LoadResult roomResult = roomLoader.load();
            roomResult.printSummary();

            System.out.println("Кімнати в репозиторії:");
            roomRepository.getAll().forEach(System.out::println);

            // Обробка пошкодженого JSON
            System.out.println("\n=== ПЕРЕВІРКА ПОШКОДЖЕНОГО ФАЙЛУ ===");

            GuestRepository brokenRepository = new GuestRepository();

            DataLoader<Guest> brokenLoader = new DataLoader<>(
                    guestStorage,
                    brokenRepository,
                    validator,
                    Path.of(config.getBrokenFile())
            );

            LoadResult brokenResult = brokenLoader.load();
            brokenResult.printSummary();

            // Збереження завантажених даних
            System.out.println("\n=== ЗБЕРЕЖЕННЯ ДАНИХ ===");

            Path savedGuests = Path.of("data/guests-saved.json");
            Path savedRooms = Path.of("data/rooms-saved.yaml");

            guestStorage.save(savedGuests, guestRepository.getAll());
            roomStorage.save(savedRooms, roomRepository.getAll());

            System.out.println("Гостей збережено у: " + savedGuests);
            System.out.println("Кімнати збережено у: " + savedRooms);

            // Повторне читання збережених файлів
            System.out.println("\n=== ПОВТОРНЕ ЧИТАННЯ ===");

            System.out.println("Повторно прочитано гостей: "
                    + guestStorage.load(savedGuests).size());

            System.out.println("Повторно прочитано кімнат: "
                    + roomStorage.load(savedRooms).size());
        }
    }
}
