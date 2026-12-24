package ru.suntsov.classes;

@FunctionalInterface
public interface CollectionAdd<P, T> {
    void add(P collection, T elem);
}