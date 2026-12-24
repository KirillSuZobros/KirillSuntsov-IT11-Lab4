package ru.suntsov.classes;

@FunctionalInterface
public interface CollectionCreator<P> {
    P create();
}