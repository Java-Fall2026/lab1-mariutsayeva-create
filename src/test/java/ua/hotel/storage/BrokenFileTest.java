
package ua.hotel.storage;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ua.hotel.Guest;
import ua.hotel.GuestRepository;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class BrokenFileTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldHandleBrokenJsonFile() throws Exception {
        Path file = tempDir.resolve("broken.json");

        Files.writeString(file, """
                [
                  {"passportNumber": "AA123456",
                   "firstName": "Olena",
                   "lastName": "Test",
                   "birthDate": "1998-04-12"}
                  THIS IS NOT VALID JSON
                ]
                """);

        FileStorage<Guest> storage =
                new FileStorage<>(Guest.class);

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

            assertEquals(0, result.loadedRecords());
            assertEquals(1, result.rejectedRecords());
            assertFalse(result.errors().isEmpty());
            assertEquals(0, repository.getAll().size());
        }
    }
}
