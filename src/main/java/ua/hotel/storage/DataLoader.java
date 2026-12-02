
package ua.hotel.storage;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import ua.common.GenericRepository;
import ua.hotel.DataFormat;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class DataLoader<T> {

    private final FileStorage<T> storage;
    private final GenericRepository<T> repository;
    private final Validator validator;
    private final String filePath;
    private final DataFormat format;

    public DataLoader(
            FileStorage<T> storage,
            GenericRepository<T> repository,
            Validator validator,
            String filePath,
            DataFormat format
    ) {
        this.storage = storage;
        this.repository = repository;
        this.validator = validator;
        this.filePath = filePath;
        this.format = format;
    }

    public LoadResult load() {
        List<String> errors = new ArrayList<>();
        int total = 0;
        int loaded = 0;

        try {
            List<T> records = storage.load(filePath, format);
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
                    continue;
                }

                if (repository.add(record)) {
                    loaded++;
                } else {
                    errors.add("Запис " + (i + 1)
                            + ": дублікат ідентифікатора");
                }
            }

        } catch (IOException | RuntimeException exception) {
            errors.add("Помилка читання файлу: "
                    + exception.getMessage());
        }

        return new LoadResult(
                total,
                loaded,
                total - loaded,
                errors
        );
    }
}
