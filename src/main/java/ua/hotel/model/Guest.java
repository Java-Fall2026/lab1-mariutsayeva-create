
package ua.hotel.model;

import java.time.LocalDate;

public record Guest(
        String passportNumber,
        String firstName,
        String lastName,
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
