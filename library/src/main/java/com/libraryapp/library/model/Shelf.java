package com.libraryapp.library.model;

import java.util.List;

public class Shelf {
    private List<Book> books;

    public Shelf(List<Book> books) {
        this.books = books;
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Shelf:\n");
        for (Book b : books) {
            sb.append("  ").append(b).append("\n");
        }
        return sb.toString();
    }
}
