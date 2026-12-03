
package ua.hotel.storage;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import ua.common.GenericRepository;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class DataLoader<T> {

    private final FileStorage<T> storage;
    private final GenericRepository<T> repository;
    private final Validator validator;
    private final Path file;

    public DataLoader(
            FileStorage<T> storage,
            GenericRepository<T> repository,
            Validator validator,
            Path file
    ) {
        this.storage = storage;
        this.repository = repository;
        this.validator = validator;
        this.file = file;
    }

    public LoadResult load() {
        List<String> errors = new ArrayList<>();
        int total = 0;
        int loaded = 0;
        int rejected = 0;

        try {
            List<T> records = storage.load(file);
            total = records.size();

            for (int i = 0; i < records.size(); i++) {
                T record = records.get(i);

                Set<ConstraintViolation<T>> violations =
                        validator.validate(record);

                if (!violations.isEmpty()) {
                    for (ConstraintViolation<T> violation : violations) {
                        errors.add("Запис " + (i + 1) + ": "
                                + violation.getMessage());
                    }
                    rejected++;
                    continue;
                }

                if (repository.add(record)) {
                    loaded++;
                } else {
                    rejected++;
                    errors.add("Запис " + (i + 1)
                            + ": дублікат ідентифікатора");
                }
            }

        } catch (IOException | RuntimeException exception) {
            errors.add("Помилка читання файлу: "
                    + exception.getMessage());
            rejected = total == 0 ? 1 : total;
        }

        return new LoadResult(total, loaded, rejected, errors);
    }
}
