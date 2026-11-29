package ua.hotel;

public record Guest(
        String passportNumber,
        String firstName,
        String lastName,
        java.time.LocalDate birthDate
) implements Comparable<Guest> {

    @Override
    public int compareTo(Guest other) {
        return this.passportNumber.compareTo(other.passportNumber);
    }
}
