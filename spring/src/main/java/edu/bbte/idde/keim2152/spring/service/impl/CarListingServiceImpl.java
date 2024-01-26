package edu.bbte.idde.keim2152.spring.service.impl;

import java.util.Collection;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import edu.bbte.idde.keim2152.spring.mapper.CarListingMapper;
import edu.bbte.idde.keim2152.spring.model.domain.CarListing;
import edu.bbte.idde.keim2152.spring.model.dto.incoming.CarListingIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingDetailedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingReducedDto;
import edu.bbte.idde.keim2152.spring.repository.CarListingDao;
import edu.bbte.idde.keim2152.spring.repository.exception.EntityNotFoundException;
import edu.bbte.idde.keim2152.spring.repository.exception.RepositoryException;
import edu.bbte.idde.keim2152.spring.service.CarListingService;
import edu.bbte.idde.keim2152.spring.service.exception.ServiceException;
import edu.bbte.idde.keim2152.spring.service.exception.ServiceEntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Profile({"!jpa"})
public class CarListingServiceImpl implements CarListingService {

    private final CarListingDao carListingDao;
    private final CarListingMapper carListingMapper;

    @Override
    public CarListingDetailedDto create(CarListingIncomingDto carListingIncomingDto) {
        CarListing carListing = carListingMapper.carListingIncomingToDomain(carListingIncomingDto);

        try {
            carListing = carListingDao.create(carListing);
            return carListingMapper.domainToDetailedOutgoing(carListing);
        } catch (RepositoryException e) {
            log.trace("Error creating carlisting", e);
            throw new ServiceException("Error creating carlisting", e);
        }
    }

    @Override
    public CarListingDetailedDto update(Long id, CarListingIncomingDto carListingIncomingDto) {
        CarListing carListing = carListingMapper.carListingIncomingToDomain(carListingIncomingDto);
        carListing.setId(id);

        try {
            carListing = carListingDao.update(carListing);
            return carListingMapper.domainToDetailedOutgoing(carListing);
        } catch (EntityNotFoundException e) {
            log.trace("Error updating carlisting", e);
            throw new ServiceEntityNotFoundException("Error updating carlisting", e);
        } catch (RepositoryException e) {
            log.trace("Error updating carlisting", e);
            throw new ServiceException("Error updating carlisting", e);
        }

    }

    @Override
    public void delete(Long id, Boolean failOnMissingDelete) {
        CarListing carListing = new CarListing();
        carListing.setId(id);
        
        try {
            carListingDao.delete(carListing);
        } catch (EntityNotFoundException e) {
            log.trace("Error deleting carlisting", e);
            throw new ServiceEntityNotFoundException("Error deleting carlisting", e);
        } catch (RepositoryException e) {
            log.trace("Error deleting carlisting", e);
            throw new ServiceException("Error deleting carlisting", e);
        }
    }

    @Override
    public CarListingDetailedDto findById(Long id) {
        try {
            CarListing carListing = carListingDao.findById(id);
            return carListingMapper.domainToDetailedOutgoing(carListing);
        } catch (EntityNotFoundException e) {
            log.trace("Error finding carlisting", e);
            throw new ServiceEntityNotFoundException("Error finding carlisting", e);
        } catch (RepositoryException e) {
            log.trace("Error finding carlisting", e);
            throw new ServiceException("Error finding carlisting", e);
        }
    }

    @Override
    public Collection<CarListingReducedDto> findAll() {
        try {
            Collection<CarListing> carListings = carListingDao.findAll();
            return carListingMapper.domainsToReducedOutgoings(carListings);
        } catch (RepositoryException e) {
            log.trace("Error finding all carlistings", e);
            throw new ServiceException("Error finding all carlistings", e);
        }
    }

    @Override
    public Collection<CarListingReducedDto> findByMake(String make) {
        try {
            Collection<CarListing> carListings = carListingDao.findByMake(make);
            return carListingMapper.domainsToReducedOutgoings(carListings);
        } catch (RepositoryException e) {
            log.trace("Error finding all carlistings with make filter", e);
            throw new ServiceException("Error finding all carlistings with make filter", e);
        }
    }
}
