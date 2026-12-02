
package ua.hotel;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record Guest(
        @NotBlank(message = "Номер паспорта не може бути порожнім")
        @Pattern(regexp = "^[A-Z0-9]{6,12}$",
                message = "Номер паспорта має містити від 6 до 12 великих латинських літер або цифр")
        String passportNumber,

        @NotBlank(message = "Ім'я не може бути порожнім")
        @Size(min = 2, max = 50, message = "Ім'я має містити від 2 до 50 символів")
        String firstName,

        @NotBlank(message = "Прізвище не може бути порожнім")
        @Size(min = 2, max = 50, message = "Прізвище має містити від 2 до 50 символів")
        String lastName,

        @NotNull(message = "Дата народження обов'язкова")
        @Past(message = "Дата народження має бути в минулому")
        LocalDate birthDate
) implements Comparable<Guest> {

    @Override
    public int compareTo(Guest other) {
        int result = passportNumber.compareTo(other.passportNumber);
        if (result != 0) return result;

        result = firstName.compareTo(other.firstName);
        if (result != 0) return result;

        result = lastName.compareTo(other.lastName);
        if (result != 0) return result;

        return birthDate.compareTo(other.birthDate);
    }
}
