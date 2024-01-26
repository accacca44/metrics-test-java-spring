package edu.bbte.idde.keim2152.spring.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import edu.bbte.idde.keim2152.spring.mapper.UserMapper;
import edu.bbte.idde.keim2152.spring.model.dto.incoming.UserCarlistingIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.incoming.UserIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.UserDetailedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.UserReducedDto;
import edu.bbte.idde.keim2152.spring.repository.UserDao;
import edu.bbte.idde.keim2152.spring.repository.exception.EntityNotFoundException;
import edu.bbte.idde.keim2152.spring.repository.exception.RepositoryException;
import edu.bbte.idde.keim2152.spring.service.UserService;
import edu.bbte.idde.keim2152.spring.model.domain.User;
import edu.bbte.idde.keim2152.spring.service.exception.ServiceEntityNotFoundException;
import edu.bbte.idde.keim2152.spring.service.exception.ServiceException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@Profile({"!jpa"})
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserDao userDao;
    private final UserMapper userMapper;

    @Override
    public UserDetailedDto create(UserIncomingDto userIncomingDto) {
        User user = userMapper.userIncomingToDomain(userIncomingDto);

        try {
            user = userDao.create(user);
            log.info("UserService: " + user);
            return userMapper.domainToDetailedOutgoing(user);
        } catch (RepositoryException e) {
            log.trace("Error creating user", e);
            throw new ServiceException("Error creating user", e);
        }
    }

    @Override
    public UserDetailedDto update(Long id, UserIncomingDto userIncomingDto) {
        User user = userMapper.userIncomingToDomain(userIncomingDto);
        user.setId(id);

        try {
            user = userDao.update(user);
            return userMapper.domainToDetailedOutgoing(user);
        } catch (EntityNotFoundException e) {
            log.trace("Error updating user", e);
            throw new ServiceEntityNotFoundException("Error updating user", e);
        } catch (RepositoryException e) {
            log.trace("Error updating user", e);
            throw new ServiceException("Error updating user", e);
        }
    }

    @Override
    public void delete(Long id, Boolean failOnDeleteMissing) {
        User user = new User();
        user.setId(id);
        
        try {
            userDao.delete(user);
        } catch (EntityNotFoundException e) {
            log.trace("Error deleting user", e);
            throw new ServiceEntityNotFoundException("Error deleting user", e);
        } catch (RepositoryException e) {
            log.trace("Error deleting user", e);
            throw new ServiceException("Error deleting user", e);
        }
    }

    @Override
    public UserDetailedDto findById(Long id) {
        try {
            User user = userDao.findById(id);
            return userMapper.domainToDetailedOutgoing(user);
        } catch (EntityNotFoundException e) {
            log.trace("Error finding user", e);
            throw new ServiceEntityNotFoundException("Error finding user", e);
        } catch (RepositoryException e) {
            log.trace("Error finding user", e);
            throw new ServiceException("Error finding user", e);
        }
    }

    @Override
    public Collection<UserReducedDto> findAll() {
        try {
            Collection<User> users = userDao.findAll();
            log.info("UserService: " + users);
            return userMapper.domainsToReducedOutgoings(users);
        } catch (RepositoryException e) {
            log.trace("Error finding all users", e);
            throw new ServiceException("Error finding all users", e);
        }
    }

    @Override
    public Collection<UserReducedDto> findByEmail(String email) {
        try {
            User user = userDao.findByEmail(email);
            List<User> users = new ArrayList<>(); 
            users.add(user);
            return userMapper.domainsToReducedOutgoings(users);
        } catch (RepositoryException e) {
            log.trace("Error finding users", e);
            throw new ServiceException("Error finding users", e);
        }
    }

    @Override
    public UserDetailedDto createCarListing(Long userId, UserCarlistingIncomingDto userCarlistingIncomingDto) {
        throw new UnsupportedOperationException("Unimplemented method 'createCarListing'");
    }

    @Override
    public UserDetailedDto deleteCarListing(Long userId, Long carListingId) {
        throw new UnsupportedOperationException("Unimplemented method 'deleteCarListing'");
    }
    
    
}
