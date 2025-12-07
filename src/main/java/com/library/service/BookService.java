package com.library.service;

import com.library.dao.impl.BookDAOImpl;
import com.library.model.Book;

import java.util.List;

public class BookService {
    private final BookDAOImpl bookDAO = new BookDAOImpl();

    public Book create(Book book) {
        return bookDAO.save(book);
    }

    public Book find(Integer id) {
        return bookDAO.findById(id);
    }

    public List<Book> listAll() {
        return bookDAO.findAll();
    }

    public Book update(Book book) {
        return bookDAO.update(book);
    }

    public void delete(Integer id) {
        bookDAO.delete(id);
    }
}
