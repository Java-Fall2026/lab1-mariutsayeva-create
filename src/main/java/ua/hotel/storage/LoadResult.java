
package ua.hotel.storage;

import java.util.List;

public record LoadResult(
        int totalRecords,
        int loadedRecords,
        int rejectedRecords,
        List<String> errors
) {
    public LoadResult {
        errors = List.copyOf(errors);
    }

    public boolean isSuccessful() {
        return rejectedRecords == 0;
    }

    public void printSummary() {
        System.out.println("Усього записів: " + totalRecords);
        System.out.println("Успішно завантажено: " + loadedRecords);
        System.out.println("Відхилено: " + rejectedRecords);

        for (String error : errors) {
            System.out.println("Помилка: " + error);
        }
    }
}
