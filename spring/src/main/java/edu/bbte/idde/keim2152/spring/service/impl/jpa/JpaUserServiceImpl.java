package edu.bbte.idde.keim2152.spring.service.impl.jpa;

import java.util.Collection;
import java.util.Optional;

import org.springframework.context.annotation.Profile;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import edu.bbte.idde.keim2152.spring.mapper.UserMapper;
import edu.bbte.idde.keim2152.spring.model.domain.User;
import edu.bbte.idde.keim2152.spring.model.dto.incoming.UserIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.UserDetailedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.UserReducedDto;
import edu.bbte.idde.keim2152.spring.repository.impl.jpa.JpaUserDao;
import edu.bbte.idde.keim2152.spring.service.UserService;
import edu.bbte.idde.keim2152.spring.service.exception.ServiceEntityNotFoundException;
import edu.bbte.idde.keim2152.spring.service.exception.ServiceException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Profile({"jpa"})
@AllArgsConstructor
@Slf4j
public class JpaUserServiceImpl implements UserService{
    private final JpaUserDao jpaUserDao;
    private final UserMapper userMapper;


    @Override
    public UserDetailedDto create(UserIncomingDto userIncomingDto) {
        User user = userMapper.userIncomingToDomain(userIncomingDto);

        try {
            user = jpaUserDao.save(user);
            return userMapper.domainToDetailedOutgoing(user);
        } catch (DataAccessException e) {
            log.trace("Error creating user", e);
            throw new ServiceException("Error creating user", e);
        }
    }

    @Override
    public UserDetailedDto update(Long id, UserIncomingDto userIncomingDto) {
        User user = userMapper.userIncomingToDomain(userIncomingDto);
        user.setId(id);

        Optional<User> userOptional;
        if (jpaUserDao.existsById(id)) {
            try {
                userOptional = jpaUserDao.findById(id);
            } catch (DataAccessException e) {
                log.trace("Error updating user", e);
                throw new ServiceException("Error updating user", e);
            }
        } else {
            log.trace("Error updating user");
            throw new ServiceEntityNotFoundException("Error updating user");
        }

        if (userOptional.isEmpty()) {
            log.trace("Error updating carlisting");
            throw new ServiceEntityNotFoundException("Error updating user");
        }

        try {
            user = jpaUserDao.save(user);
            return userMapper.domainToDetailedOutgoing(user);
        } catch (DataAccessException e) {
            log.trace("Error updating user", e);
            throw new ServiceException("Error updating user", e);
        }
    }

    @Override
    public void delete(Long id) {
        Optional<User> userOptional;

        try {
            userOptional = jpaUserDao.findById(id);
        } catch (DataAccessException e) {
            log.trace("Error deleting user", e);
            throw new ServiceException("Error deleting user", e);
        }

        if (userOptional.isEmpty()) {
            log.trace("Error deleting user");
            throw new ServiceEntityNotFoundException("Error deleting user");
        }

        try {
            jpaUserDao.delete(userOptional.get());
        } catch (DataAccessException e) {
            log.trace("Error deleting user", e);
            throw new ServiceException("Error deleting user", e);
        }
    }

    @Override
    public UserDetailedDto findById(Long id) {
        Optional<User> userOptional;

        try {
            userOptional = jpaUserDao.findById(id);
        } catch (DataAccessException e) {
            log.trace("Error finding user", e);
            throw new ServiceException("Error finding user", e);
        }

        if (userOptional.isEmpty()) {
            log.trace("Error finding user");
            throw new ServiceEntityNotFoundException("Error finding user");
        }
        
        return userMapper.domainToDetailedOutgoing(userOptional.get());
    }

    @Override
    public Collection<UserReducedDto> findAll() {
        try {
            Collection<User> users = jpaUserDao.findAll();
            return userMapper.domainsToReducedOutgoings(users);
        } catch (DataAccessException e) {
            log.trace("Error finding users", e);
            throw new ServiceException("Error finding users", e);
        }
    }

    @Override
    public Collection<UserReducedDto> findByEmail(String email) {
        try {
            Collection<User> users = jpaUserDao.findAllByEmail(email);
            return userMapper.domainsToReducedOutgoings(users);
        } catch (DataAccessException e) {
            log.trace("Error finding users", e);
            throw new ServiceException("Error finding users", e);
        }
    }
}
