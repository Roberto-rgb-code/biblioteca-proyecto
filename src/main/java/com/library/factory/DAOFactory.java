package com.library.factory;

import com.library.model.Author;
import com.library.model.Book;
import com.library.model.Library;
import com.library.model.User;

public class EntityFactory {

    public static Author createAuthor(String name, String country) {
        return new Author(name, country);
    }

    public static Library createLibrary(String name, String location) {
        return new Library(name, location);
    }

    public static User createUser(String username, String email, String membership) {
        return new User(username, email, membership);
    }

    public static Book createBook(String title, Integer year, Author author, Library library) {
        return new Book(title, year, author, library);
    }
}
