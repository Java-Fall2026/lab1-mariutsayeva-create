package ua.common;

@FunctionalInterface
public interface IdentityExtractor<T> {
    Object getIdentity(T item);
}
