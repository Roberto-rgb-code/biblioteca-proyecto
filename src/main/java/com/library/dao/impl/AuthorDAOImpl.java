package com.library.dao.impl;

import com.library.config.JPAUtil;
import com.library.dao.AuthorDAO;
import com.library.model.Author;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class AuthorDAOImpl implements AuthorDAO {

    @Override
    public Author save(Author author) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(author);
            em.getTransaction().commit();
            return author;
        } finally {
            em.close();
        }
    }

    @Override
    public Author findById(Integer id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Author.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Author> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Author> q = em.createQuery("FROM Author", Author.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public Author update(Author author) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Author merged = em.merge(author);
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
            Author a = em.find(Author.class, id);
            if (a != null) {
                em.getTransaction().begin();
                em.remove(a);
                em.getTransaction().commit();
            }
        } finally {
            em.close();
        }
    }
}
