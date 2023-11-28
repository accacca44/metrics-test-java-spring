package edu.bbte.idde.keim2152.backend.repository;

import edu.bbte.idde.keim2152.backend.model.User;

import java.util.List;

public interface UserDao {
    User createUser(User user);

    void update(User user);

    void delete(User user);

    User findById(Long id);

    List<User> findAll();

    User findByEmail(String email);

}
