package edu.bbte.idde.keim2152.spring.repository.impl.jpa;

import java.util.Collection;

import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.bbte.idde.keim2152.spring.model.domain.User;

@Repository
@Profile({"jpa"})
public interface JpaUserDao extends JpaRepository<User, Long> {
    Collection<User> findAllByEmail(String email);
}
