package edu.bbte.idde.keim2152.backend.repository.inmemorydb;

import edu.bbte.idde.keim2152.backend.model.User;
import edu.bbte.idde.keim2152.backend.repository.UserDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryUserDao implements UserDao {
    private static final Logger logger = LoggerFactory.getLogger(UserDao.class);
    private final Map<Long, User> userDatabase = new ConcurrentHashMap<>();
    private final AtomicLong lastUserId = new AtomicLong(1L);

    @Override
    public User create(User user) {
        Long currentUserId = lastUserId.getAndIncrement();

        if (findById(currentUserId) != null) {
            logger.error("User already exists with the same id: " + currentUserId);
        }

        user.setId(currentUserId);
        userDatabase.put(currentUserId, user);
        logger.info("User database updated with a new user: " + user);
        return user;
    }

    @Override
    public User update(User user) {
        if (findById(user.getId()) == null) {
            return null;
        }

        User newUser = new User();
        newUser.setFullName(user.getFullName());
        newUser.setEmail(user.getEmail());
        newUser.setId(user.getId());

        userDatabase.replace(user.getId(), newUser);
        logger.info("User updated successfully!");
        return newUser;
    }

    @Override
    public void delete(User user) {
        if (findById(user.getId()) == null) {
            logger.error("User with given id: " + user.getId() + " not found!");
            return;
        }
        userDatabase.remove(user.getId());
        logger.info("User deleted successfully!");
    }

    @Override
    public User findById(Long id) {
        return userDatabase.get(id);
    }

    @Override
    public Collection<User> findAll() {
        return userDatabase.values();
    }

    @Override
    public List<User> findByEmail(String email) {
        User dummyUser = userDatabase.values().stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst()
                .orElse(null);
        List<User> list = new ArrayList<>();
        list.add(dummyUser);
        return list;
    }
}
