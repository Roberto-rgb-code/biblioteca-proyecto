package com.library.service;

import com.library.dao.impl.LibraryDAOImpl;
import com.library.model.Library;
import java.util.List;

public class LibraryService {
    private final LibraryDAOImpl dao = new LibraryDAOImpl();

    public Library create(Library l) { return dao.save(l); }
    public Library find(Integer id) { return dao.findById(id); }
    public List<Library> listAll() { return dao.findAll(); }
    public Library update(Library l) { return dao.update(l); }
    public void delete(Integer id) { dao.delete(id); }
}
