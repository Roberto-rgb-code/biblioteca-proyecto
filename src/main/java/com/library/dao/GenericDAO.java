package com.library.dao;

import java.util.List;

public interface GenericDAO<T, ID> {
    T save(T t);
    T findById(ID id);
    List<T> findAll();
    T update(T t);
    void delete(ID id);
}
