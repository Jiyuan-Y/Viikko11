package com.example.viikko11;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

// Generic repository
public class Repository<T extends SoccerEntity> {
    protected final List<T> items;

    public Repository() {
        // Empty repository
        items = new ArrayList<>();
    }

    public Repository(List<T> items) {
        // Copy input list
        this.items = new ArrayList<>();
        if (items != null) {
            for (T item : items) {
                add(item);
            }
        }
    }

    public void add(T item) {
        // Add one item
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        items.add(item);
    }

    public List<T> getAll() {
        // Return all items
        return new ArrayList<>(items);
    }

    public List<T> filter(Predicate<T> predicate) {
        // Lambda filtering
        if (predicate == null) {
            throw new IllegalArgumentException("Predicate cannot be null.");
        }
        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    public List<T> sort(Comparator<T> comparator) {
        // Lambda sorting
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null.");
        }
        return items.stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }
}