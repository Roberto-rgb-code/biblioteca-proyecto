package com.library.dao;

import com.library.model.Book;

public interface BookDAO extends GenericDAO<Book, Integer> {
    // aquí puedes agregar métodos específicos, por ej:
    // List<Book> findByTitle(String title);
}
