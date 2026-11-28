
package ua.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class GenericRepository<T> {

    private static final Logger log =
            LoggerFactory.getLogger(GenericRepository.class);

    private final List<T> items = new ArrayList<>();
    private final IdentityExtractor<T> identityExtractor;

    public GenericRepository(IdentityExtractor<T> identityExtractor) {
        this.identityExtractor = Objects.requireNonNull(identityExtractor);
    }

    public boolean add(T item) {
        Objects.requireNonNull(item);

        Object identity = identityExtractor.getIdentity(item);

        if (findByIdentity(identity).isPresent()) {
            log.warn("Duplicate item with identity: {}", identity);
            return false;
        }

        items.add(item);
        log.info("Item added with identity: {}", identity);
        return true;
    }

    public boolean removeByIdentity(Object identity) {
        boolean removed = items.removeIf(item ->
                Objects.equals(identityExtractor.getIdentity(item), identity));

        if (removed) {
            log.info("Item removed with identity: {}", identity);
        } else {
            log.warn("Item not found for removal: {}", identity);
        }

        return removed;
    }

    public List<T> getAll() {
        log.info("Returning all {} items", items.size());
        return List.copyOf(items);
    }

    public Optional<T> findByIdentity(Object identity) {
        return items.stream()
                .filter(item -> Objects.equals(
                        identityExtractor.getIdentity(item), identity))
                .findFirst();
    }
}
