
package ua.hotel.storage;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ua.hotel.Guest;
import ua.hotel.GuestRepository;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class DataLoaderTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldLoadValidRecordsAndRejectInvalidAndDuplicateRecords()
            throws Exception {

        FileStorage<Guest> storage =
                new FileStorage<>(Guest.class);

        Guest validGuest = new Guest(
                "AA123456",
                "Olena",
                "Shevchenko",
                LocalDate.of(1998, 4, 12)
        );

        Guest invalidGuest = new Guest(
                "bad!",
                "",
                "Ivanenko",
                LocalDate.of(2030, 1, 1)
        );

        List<Guest> guests = List.of(
                validGuest,
                invalidGuest,
                validGuest
        );

        Path file = tempDir.resolve("guests.json");
        storage.save(file, guests);

        GuestRepository repository = new GuestRepository();

        try (ValidatorFactory factory =
                     Validation.buildDefaultValidatorFactory()) {

            Validator validator = factory.getValidator();

            DataLoader<Guest> loader = new DataLoader<>(
                    storage,
                    repository,
                    validator,
                    file
            );

            LoadResult result = loader.load();

            assertEquals(3, result.totalRecords());
            assertEquals(1, result.loadedRecords());
            assertEquals(2, result.rejectedRecords());
            assertFalse(result.errors().isEmpty());
            assertEquals(1, repository.getAll().size());
        }
    }
}
