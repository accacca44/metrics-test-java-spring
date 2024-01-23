package edu.bbte.idde.keim2152.spring.repository.impl.jpa;

import java.awt.print.Pageable;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.bbte.idde.keim2152.spring.model.domain.User;

@Repository
public interface JpaUserDao extends JpaRepository<User, Long> {
    Collection<User> findAllByEmail(String email);

    Optional<User> findByUsername(String username);

    Boolean existsByUsername(String username);

    Boolean existsByEmail(String email);
}
