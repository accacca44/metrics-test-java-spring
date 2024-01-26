package edu.bbte.idde.keim2152.spring.service.impl.jpa;

import java.util.Collection;
import java.util.Optional;

import edu.bbte.idde.keim2152.spring.service.exception.MissingException;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import edu.bbte.idde.keim2152.spring.mapper.CarListingMapper;
import edu.bbte.idde.keim2152.spring.model.domain.CarListing;
import edu.bbte.idde.keim2152.spring.model.dto.incoming.CarListingIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingDetailedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingReducedDto;
import edu.bbte.idde.keim2152.spring.repository.impl.jpa.JpaCarListingDao;
import edu.bbte.idde.keim2152.spring.service.CarListingService;
import edu.bbte.idde.keim2152.spring.service.exception.ServiceEntityNotFoundException;
import edu.bbte.idde.keim2152.spring.service.exception.ServiceException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Profile({"jpa"})
@RequiredArgsConstructor
@Slf4j
public class JpaCarListingServiceImpl implements CarListingService {
    private final JpaCarListingDao jpaCarListingDao;
    private final CarListingMapper carListingMapper;

    @Override
    public CarListingDetailedDto create(CarListingIncomingDto carListingIncomingDto) {
        CarListing carListing = carListingMapper.carListingIncomingToDomain(carListingIncomingDto);

        try {
            carListing = jpaCarListingDao.save(carListing);
            return carListingMapper.domainToDetailedOutgoing(carListing);
        } catch (DataAccessException e) {
            log.trace("Error creating carlisting", e);
            throw new ServiceException("Error creating carlisting", e);
        }
    }

    @Override
    public CarListingDetailedDto update(Long id, CarListingIncomingDto carListingIncomingDto) {
        CarListing carListing = carListingMapper.carListingIncomingToDomain(carListingIncomingDto);
        carListing.setId(id);

        Optional<CarListing> carListingOptional;
        if (jpaCarListingDao.existsById(id)) {
            try {
                carListingOptional = jpaCarListingDao.findById(id);
            } catch (DataAccessException e) {
                log.trace("Error updating carlisting", e);
                throw new ServiceException("Error updating carlisting", e);
            }
        } else {
            log.trace("Error updating carlisting");
            throw new ServiceEntityNotFoundException("Error updating carlisting");
        }

        if (carListingOptional.isEmpty()) {
            log.trace("Error updating carlisting");
            throw new ServiceEntityNotFoundException("Error updating carlisting");
        }

        try {
            carListing = jpaCarListingDao.save(carListing);
            return carListingMapper.domainToDetailedOutgoing(carListing);
        } catch (DataAccessException e) {
            log.trace("Error updating carlisting", e);
            throw new ServiceException("Error updating carlisting", e);
        }
    }


    @Override
    public void delete(Long id, Boolean failOnMissingDelete) {
        Optional<CarListing> carListing;

        try {
            carListing = jpaCarListingDao.findById(id);
        } catch (DataAccessException e) {
            log.trace("Error deleting carlisting", e);
            throw new ServiceException("Error deleting carlisting", e);
        }

        if (carListing.isEmpty() && failOnMissingDelete) {
            log.trace("Error deleting car listings");
            throw new MissingException("Carlisting");
        }

        try {
            jpaCarListingDao.delete(carListing.get());
        } catch (DataAccessException e) {
            log.trace("Error deleting carlisting", e);
            throw new ServiceException("Error deleting carlisting", e);
        }
    }

    @Override
    public CarListingDetailedDto findById(Long id) {
        Optional<CarListing> carListing;

        try {
            carListing = jpaCarListingDao.findById(id);
        } catch (DataAccessException e) {
            log.trace("Error finding carlisting", e);
            throw new ServiceException("Error finding carlisting", e);
        }

        if (carListing.isEmpty()) {
            log.trace("Error finding carlisting");
            throw new ServiceEntityNotFoundException("Error finding carlisting");
        }
        
        return carListingMapper.domainToDetailedOutgoing(carListing.get());
    }

    @Override
    public Collection<CarListingReducedDto> findAll() {
        try {
            Collection<CarListing> carListings = jpaCarListingDao.findAll();
            return carListingMapper.domainsToReducedOutgoings(carListings);
        } catch (DataAccessException e) {
            log.trace("Error finding carlisting", e);
            throw new ServiceException("Error finding carlisting", e);
        }
    }
    
    @Override
    public Collection<CarListingReducedDto> findByMake(String make) {
        try {
            Collection<CarListing> carListings = jpaCarListingDao.findAllByMake(make);
            return carListingMapper.domainsToReducedOutgoings(carListings);
        } catch (DataAccessException e) {
            log.trace("Error finding carlisting", e);
            throw new ServiceException("Error finding carlisting", e);
        }
    }
}
