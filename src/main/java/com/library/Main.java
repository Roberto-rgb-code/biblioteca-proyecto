package com.library;

import com.library.factory.EntityFactory;
import com.library.model.*;
import com.library.service.*;

public class Main {
    public static void main(String[] args) {

        AuthorService authorService = new AuthorService();
        LibraryService libraryService = new LibraryService();
        UserService userService = new UserService();
        BookService bookService = new BookService();

        Author a = authorService.create(EntityFactory.createAuthor("George Orwell", "UK"));
        Library l = libraryService.create(EntityFactory.createLibrary("Central Library", "Downtown"));
        User u = userService.create(EntityFactory.createUser("kevin", "test@mail.com", "Premium"));

        Book b = EntityFactory.createBook("1984", 1949, a, l);
        bookService.create(b);

        System.out.println("Autor creado: " + a);
        System.out.println("Librería creada: " + l);
        System.out.println("Usuario creado: " + u);
        System.out.println("Libro creado: " + b);

        System.out.println("\nListado de libros:");
        bookService.listAll().forEach(System.out::println);
    }
}
