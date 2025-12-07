package com.library.service;

import com.library.dao.impl.UserDAOImpl;
import com.library.model.User;
import java.util.List;

public class UserService {
    private final UserDAOImpl dao = new UserDAOImpl();

    public User create(User u) { return dao.save(u); }
    public User find(Integer id) { return dao.findById(id); }
    public List<User> listAll() { return dao.findAll(); }
    public User update(User u) { return dao.update(u); }
    public void delete(Integer id) { dao.delete(id); }
}
