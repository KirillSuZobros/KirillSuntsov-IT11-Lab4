package ru.suntsov.classes;

@FunctionalInterface
public interface Filter<T> {
    boolean test(T value);
}