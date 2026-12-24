package ru.suntsov.classes;

@FunctionalInterface
public interface Shorten<T> {
    T shorten(T value1, T value2);
}