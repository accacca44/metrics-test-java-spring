package edu.bbte.idde.keim2152.spring.repository.impl.inmemory;

import java.util.Collection;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.stream.Collectors;

import edu.bbte.idde.keim2152.spring.model.domain.User;
import edu.bbte.idde.keim2152.spring.repository.UserDao;
import edu.bbte.idde.keim2152.spring.repository.exception.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
@Profile({"dev"})
public class InMemoryUserDao implements UserDao {
    private final Map<Long, User> database = new ConcurrentHashMap<>();
    private final AtomicLong lastId = new AtomicLong(1L);
    
    @Override
    public User create(User user) {
        Long currentId = lastId.getAndIncrement();
        user.setId(currentId);

        database.put(currentId, user);
        log.info("Database updated with new a new user: " + user);
        return user;
    }

    @Override
    public User update(User user) {
        if (findById(user.getId()) == null) {
            throw new EntityNotFoundException();
        }

        User newUser = new User();
        newUser.setEmail(user.getEmail());
        newUser.setId(user.getId());
        newUser.setFullName(user.getFullName());

        database.replace(user.getId(), newUser);
        log.info("User updated successfully!");
        return newUser;
    }

    @Override
    public void delete(User user) {
        if (findById(user.getId()) == null) {
            // Lazy delete -> If not found, do nothing
            log.error("User with given id: " + user.getId() + " not found!");
            return;
        }
        database.remove(user.getId());
        log.info("User deleted successfully!");
    }

    @Override
    public User findById(Long id) {
        if (database.containsKey(id)) {
            return database.get(id);
        }
        throw new EntityNotFoundException();
    }

    @Override
    public Collection<User> findAll() {
        return database.values();
    }

    @Override
    public User findByEmail(String email) {
        var users = database.values().stream().filter(e -> e.getEmail().equals(email)).collect(Collectors.toList());
        if (users.isEmpty()) {
            throw new EntityNotFoundException("No user with given email");
        }
        return users.get(0);
    }
    
}
