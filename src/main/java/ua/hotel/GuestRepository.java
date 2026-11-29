
package ua.hotel;

import ua.common.GenericRepository;
import ua.common.SortOrder;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class GuestRepository extends GenericRepository<Guest> {

    public GuestRepository() {
        super("guests", Guest::passportNumber);
    }

    // Пошук за частковим збігом імені або прізвища
    public List<Guest> findByNamePart(String text) {
        String search = text.toLowerCase();

        return findBy(guest ->
                guest.firstName().toLowerCase().contains(search)
                        || guest.lastName().toLowerCase().contains(search));
    }

    // Пошук за діапазоном дат народження
    public List<Guest> findByBirthDateRange(
            LocalDate from, LocalDate to) {
        return findBy(guest ->
                !guest.birthDate().isBefore(from)
                        && !guest.birthDate().isAfter(to));
    }

    // Пошук за двома умовами
    public List<Guest> findByLastNameAndFirstName(
            String lastName, String firstName) {
        return findBy(guest ->
                guest.lastName().equalsIgnoreCase(lastName)
                        && guest.firstName().equalsIgnoreCase(firstName));
    }

    // Сортування за прізвищем та іменем
    public List<Guest> sortByName(SortOrder order) {
        Comparator<Guest> comparator =
                Comparator.comparing(Guest::lastName)
                        .thenComparing(Guest::firstName);

        if (order == SortOrder.DESC) {
            comparator = comparator.reversed();
        }

        return findAllSorted(comparator);
    }

    // Сортування за датою народження
    public List<Guest> sortByBirthDate(SortOrder order) {
        Comparator<Guest> comparator =
                Comparator.comparing(Guest::birthDate);

        if (order == SortOrder.DESC) {
            comparator = comparator.reversed();
        }

        return findAllSorted(comparator);
    }

    // Сортування за природним порядком
    public List<Guest> sortByPassport(SortOrder order) {
        return findAllSortedByIdentity(order);
    }

    // Групування за прізвищем
    public Map<String, List<Guest>> groupByLastName() {
        return groupBy(Guest::lastName);
    }

    // Підрахунок гостей за роком народження
    public Map<Integer, Long> countByBirthYear() {
        return countBy(guest -> guest.birthDate().getYear());
    }

    // Загальна кількість гостей
    public long totalGuests() {
        return stream().count();
    }
}

