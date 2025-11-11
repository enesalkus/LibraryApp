package com.libraryapp.library.config;

import com.libraryapp.library.model.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class LibraryConfig {

    @Bean
    public User availableUser() {
        return new User(0, "Available", "Book");
    }

    @Bean
    public User thomasSmith() {
        return new User(502, "Thomas", "Smith");
    }

    @Bean
    public Book book1(User availableUser) {
        return new Book("Book One", "Author A", availableUser);
    }

    @Bean
    public Book book2(User availableUser) {
        return new Book("Book Two", "Author B", availableUser);
    }

    @Bean
    public Book book3(User thomasSmith) {
        return new Book("Book Three", "Author C", thomasSmith);
    }

    @Bean
    public Book book4(User availableUser) {
        return new Book("Book Four", "Author D", availableUser);
    }

    @Bean
    public Book book5(User availableUser) {
        return new Book("Book Five", "Author E", availableUser);
    }

    @Bean
    public Book book6(User thomasSmith) {
        return new Book("Book Six", "Author F", thomasSmith);
    }

    @Bean
    public Shelf shelf1(Book book1, Book book2, Book book3) {
        return new Shelf(Arrays.asList(book1, book2, book3));
    }

    @Bean
    public Shelf shelf2(Book book4, Book book5, Book book6) {
        return new Shelf(Arrays.asList(book4, book5, book6));
    }

    @Bean
    public Library library(Shelf shelf1, Shelf shelf2) {
        return new Library(Arrays.asList(shelf1, shelf2));
    }
}
