package com.library;

import com.library.dao.impl.AuthorDAOImpl;
import com.library.model.Author;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class AuthorTest {

    private AuthorDAOImpl dao;

    @BeforeEach
    void setup() {
        dao = new AuthorDAOImpl();
    }

    @Test
    void createAuthor() {
        Author a = new Author("Test Author", "MX");
        dao.save(a);

        assertNotNull(a.getId());
        Author found = dao.findById(a.getId());
        assertEquals("Test Author", found.getName());
    }
}
