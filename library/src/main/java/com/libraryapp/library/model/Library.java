package com.libraryapp.library.model;

import java.util.List;

public class Library {
    private List<Shelf> shelves;

    public Library(List<Shelf> shelves) {
        this.shelves = shelves;
    }

    public List<Shelf> getShelves() {
        return shelves;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Library:\n");
        for (Shelf s : shelves) {
            sb.append(s).append("\n");
        }
        return sb.toString();
    }
}
