
package ua.hotel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.common.SortOrder;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GuestRepositoryTest {

    private GuestRepository repository;

    @BeforeEach
    void setUp() {
        repository = new GuestRepository();

        repository.add(new Guest("AA003", "Olena", "Shevchenko",
                LocalDate.of(1995, 5, 10)));
        repository.add(new Guest("AA001", "Ivan", "Petrenko",
                LocalDate.of(1990, 3, 15)));
        repository.add(new Guest("AA002", "Maria", "Kovalenko",
                LocalDate.of(2000, 8, 20)));
    }

    @Test
    void shouldAddGuest() {
        assertEquals(3, repository.getAll().size());
    }

    @Test
    void shouldRejectDuplicatePassport() {
        assertFalse(repository.add(new Guest("AA001", "Other", "Person",
                LocalDate.of(1980, 1, 1))));
    }

    @Test
    void shouldFindGuestByNamePart() {
        assertEquals(1, repository.findByNamePart("olen").size());
    }

    @Test
    void shouldFindGuestsByBirthDateRange() {
        assertEquals(2, repository.findByBirthDateRange(
                LocalDate.of(1990, 1, 1),
                LocalDate.of(1999, 12, 31)).size());
    }

    @Test
    void shouldFindGuestByTwoCriteria() {
        assertEquals(1, repository.findByLastNameAndFirstName(
                "Petrenko", "Ivan").size());
    }

    @Test
    void shouldSortGuestsAscendingByName() {
        assertEquals("Kovalenko",
                repository.sortByName(SortOrder.ASC)
                        .get(0).lastName());
    }

    @Test
    void shouldSortGuestsDescendingByName() {
        assertEquals("Shevchenko",
                repository.sortByName(SortOrder.DESC)
                        .get(0).lastName());
    }

    @Test
    void shouldGroupGuestsByLastName() {
        assertEquals(1,
                repository.groupByLastName().get("Petrenko").size());
    }

    @Test
    void shouldCountGuestsByBirthYear() {
        assertEquals(1,
                repository.countByBirthYear().get(1995));
    }

    @Test
    void shouldCountAllGuests() {
        assertEquals(3, repository.totalGuests());
    }
}
