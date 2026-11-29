
package ua.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GenericRepository<T> {

    private static final Logger log =
            LoggerFactory.getLogger(GenericRepository.class);

    private final String repositoryName;
    private final List<T> items = new ArrayList<>();
    private final IdentityExtractor<T> identityExtractor;

    public GenericRepository(IdentityExtractor<T> identityExtractor) {
        this("repository", identityExtractor);
    }

    public GenericRepository(
            String repositoryName,
            IdentityExtractor<T> identityExtractor) {
        this.repositoryName = Objects.requireNonNull(repositoryName);
        this.identityExtractor = Objects.requireNonNull(identityExtractor);
    }

    public boolean add(T item) {
        Objects.requireNonNull(item);

        Object identity = identityExtractor.getIdentity(item);

        if (findByIdentity(identity).isPresent()) {
            log.warn("{}: duplicate identity {}", repositoryName, identity);
            return false;
        }

        items.add(item);
        log.info("{}: added item {}", repositoryName, identity);
        return true;
    }

    public boolean removeByIdentity(Object identity) {
        boolean removed = items.removeIf(item ->
                Objects.equals(identityExtractor.getIdentity(item), identity));

        if (removed) {
            log.info("{}: removed item {}", repositoryName, identity);
        } else {
            log.warn("{}: item {} not found", repositoryName, identity);
        }

        return removed;
    }

    public List<T> getAll() {
        log.info("{}: returning {} items", repositoryName, items.size());
        return List.copyOf(items);
    }

    public Optional<T> findByIdentity(Object identity) {
        Optional<T> result = items.stream()
                .filter(item -> Objects.equals(
                        identityExtractor.getIdentity(item), identity))
                .findFirst();

        logSearch("identity " + identity, result.isPresent() ? 1 : 0);
        return result;
    }

    public List<T> findAllSorted(Comparator<T> comparator) {
        List<T> result = items.stream()
                .sorted(comparator)
                .collect(Collectors.toList());

        log.info("{}: sorted by comparator, {} items",
                repositoryName, result.size());

        return result;
    }

    public List<T> findAllSortedByIdentity(SortOrder order) {
        Comparator<T> comparator = this::compareByIdentity;

        if (order == SortOrder.DESC) {
            comparator = comparator.reversed();
        }

        List<T> result = items.stream()
                .sorted(comparator)
                .collect(Collectors.toList());

        log.info("{}: sorted by identity {}, {} items",
                repositoryName, order, result.size());

        return result;
    }

    @SuppressWarnings("unchecked")
    private int compareByIdentity(T first, T second) {
        Object firstId = identityExtractor.getIdentity(first);
        Object secondId = identityExtractor.getIdentity(second);

        if (firstId == null && secondId == null) return 0;
        if (firstId == null) return -1;
        if (secondId == null) return 1;

        if (!(firstId instanceof Comparable<?>)) {
            throw new IllegalStateException(
                    "Identity must implement Comparable");
        }

        return ((Comparable<Object>) firstId).compareTo(secondId);
    }

    public List<T> findBy(Predicate<T> predicate) {
        List<T> result = items.stream()
                .filter(predicate)
                .collect(Collectors.toList());

        logSearch("custom criteria", result.size());
        return result;
    }

    public Optional<T> findFirst(Predicate<T> predicate) {
        Optional<T> result = items.stream()
                .filter(predicate)
                .findFirst();

        logSearch("findFirst", result.isPresent() ? 1 : 0);
        return result;
    }

    public <K> Map<K, List<T>> groupBy(Function<T, K> classifier) {
        Map<K, List<T>> result = items.stream()
                .collect(Collectors.groupingBy(classifier));

        log.info("{}: created {} groups", repositoryName, result.size());
        return result;
    }

    public <K> Map<K, Long> countBy(Function<T, K> classifier) {
        Map<K, Long> result = items.stream()
                .collect(Collectors.groupingBy(
                        classifier, Collectors.counting()));

        log.info("{}: counted {} groups", repositoryName, result.size());
        return result;
    }

    public Stream<T> stream() {
        log.info("{}: creating stream", repositoryName);
        return items.stream();
    }

    private void logSearch(String criteria, long found) {
        if (found == 0) {
            log.warn("{}: search '{}' returned no results",
                    repositoryName, criteria);
        } else {
            log.info("{}: search '{}' found {} items",
                    repositoryName, criteria, found);
        }
    }
}
