package ua.hotel;

import ua.common.GenericRepository;
import ua.common.SortOrder;

import java.util.Comparator;
import java.util.List;

public class GuestRepository extends GenericRepository<Guest> {

    public GuestRepository() {
        super(Guest::passportNumber);
    }

    public List<Guest> findByLastName(String lastName) {
        return findBy(guest ->
                guest.lastName().equalsIgnoreCase(lastName));
    }

    public List<Guest> sortByLastName(SortOrder order) {
        return getSorted(
                Comparator.comparing(Guest::lastName)
                        .thenComparing(Guest::firstName),
                order
        );
    }

    public List<Guest> sortByPassport(SortOrder order) {
        return getSortedNatural(order);
    }
}
