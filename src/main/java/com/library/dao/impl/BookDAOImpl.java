package com.library.dao.impl;

import com.library.config.JPAUtil;
import com.library.dao.BookDAO;
import com.library.model.Book;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class BookDAOImpl implements BookDAO {

    @Override
    public Book save(Book book) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(book);
            em.getTransaction().commit();
            return book;
        } finally {
            em.close();
        }
    }

    @Override
    public Book findById(Integer id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Book.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Book> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Book> q = em.createQuery("FROM Book", Book.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public Book update(Book book) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Book merged = em.merge(book);
            em.getTransaction().commit();
            return merged;
        } finally {
            em.close();
        }
    }

    @Override
    public void delete(Integer id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Book b = em.find(Book.class, id);
            if (b != null) {
                em.getTransaction().begin();
                em.remove(b);
                em.getTransaction().commit();
            }
        } finally {
            em.close();
        }
    }
}
