
package ua.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GenericRepositoryTest {

    private GenericRepository<String> repository;

    @BeforeEach
    void setUp() {
        repository = new GenericRepository<>(String::toString);
    }

    @Test
    void shouldAddItem() {
        assertTrue(repository.add("Guest"));
        assertEquals(1, repository.getAll().size());
    }

    @Test
    void shouldNotAddDuplicate() {
        repository.add("Guest");

        assertFalse(repository.add("Guest"));
        assertEquals(1, repository.getAll().size());
    }

    @Test
    void shouldFindItemByIdentity() {
        repository.add("Guest");

        assertEquals(
                Optional.of("Guest"),
                repository.findByIdentity("Guest")
        );
    }

    @Test
    void shouldReturnEmptyWhenItemNotFound() {
        assertTrue(repository.findByIdentity("Unknown").isEmpty());
    }

    @Test
    void shouldRemoveItem() {
        repository.add("Guest");

        assertTrue(repository.removeByIdentity("Guest"));
        assertTrue(repository.getAll().isEmpty());
    }

    @Test
    void shouldReturnAllItems() {
        repository.add("Guest");
        repository.add("Room");

        assertEquals(List.of("Guest", "Room"), repository.getAll());
    }
}
