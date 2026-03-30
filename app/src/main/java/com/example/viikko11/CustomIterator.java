package com.example.viikko11;

// Custom iterator interface
public interface CustomIterator<T> {
    // Check next item
    boolean hasNext();

    // Return next item
    T next();
}