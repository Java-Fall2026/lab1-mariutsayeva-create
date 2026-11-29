package ua.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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

    public List<T> findBy(Predicate<T> predicate) {
        List<T> result = items.stream()
                .filter(predicate)
                .collect(Collectors.toList());

        log.info("Found {} matching items", result.size());
        return result;
    }

    public Stream<T> stream() {
        log.info("Creating stream for {} items", items.size());
        return items.stream();
    }

    public List<T> getSorted(Comparator<T> comparator, SortOrder order) {
        Comparator<T> finalComparator = order == SortOrder.DESC
                ? comparator.reversed()
                : comparator;

        List<T> result = items.stream()
                .sorted(finalComparator)
                .collect(Collectors.toList());

        log.info("Sorted {} items in {} order", result.size(), order);
        return result;
    }

    public List<T> getSortedNatural(SortOrder order) {
        return getSorted((a, b) -> {
            @SuppressWarnings("unchecked")
            Comparable<T> comparable = (Comparable<T>) a;
            return comparable.compareTo(b);
        }, order);
    }

    public Map<Object, List<T>> groupBy(
            java.util.function.Function<T, Object> classifier) {

        Map<Object, List<T>> result = items.stream()
                .collect(Collectors.groupingBy(classifier));

        log.info("Grouped items into {} groups", result.size());
        return result;
    }

    public long count() {
        return items.stream().count();
    }
}
