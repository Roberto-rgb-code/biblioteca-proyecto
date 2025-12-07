package com.library.service;

import com.library.dao.impl.AuthorDAOImpl;
import com.library.model.Author;
import java.util.List;

public class AuthorService {
    private final AuthorDAOImpl dao = new AuthorDAOImpl();

    public Author create(Author a) { return dao.save(a); }
    public Author find(Integer id) { return dao.findById(id); }
    public List<Author> listAll() { return dao.findAll(); }
    public Author update(Author a) { return dao.update(a); }
    public void delete(Integer id) { dao.delete(id); }
}
