package edu.bbte.idde.keim2152.spring.repository.impl.inmemory;

import edu.bbte.idde.keim2152.spring.model.domain.CarListing;
import edu.bbte.idde.keim2152.spring.repository.CarListingDao;
import edu.bbte.idde.keim2152.spring.repository.exception.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Slf4j
@Repository
@Profile("dev")
public class InMemoryCarListingDao implements CarListingDao {
    private final Map<Long, CarListing> database = new ConcurrentHashMap<>();
    private final AtomicLong lastId = new AtomicLong(1L);

    @Override
    public CarListing create(CarListing carListing) {
        Long currentId = lastId.getAndIncrement();

        if (findById(currentId) != null) {
            log.error("Car listing already exists with the same id: " + currentId);
        }

        database.put(currentId, carListing);
        log.info("Database updated with new a new car listing: " + carListing);
        return carListing;
    }

    @Override
    public CarListing update(CarListing carListing) {
        if (findById(carListing.getId()) == null) {
            throw new EntityNotFoundException();
        }

        CarListing newCarListing = new CarListing();
        newCarListing.setMake(carListing.getMake());
        newCarListing.setModel(carListing.getModel());
        newCarListing.setPrice(carListing.getPrice());
        newCarListing.setMileage(carListing.getMileage());
        newCarListing.setPhoneNumber(carListing.getPhoneNumber());
        newCarListing.setYearOfManufacture(carListing.getYearOfManufacture());
        newCarListing.setId(carListing.getId());

        database.replace(carListing.getId(), newCarListing);
        log.info("Car listing updated successfully!");
        return newCarListing;
    }

    @Override
    public void delete(CarListing carListing) {
        if (findById(carListing.getId()) == null) {
            // Lazy delete -> If not found, do nothing
            log.error("Car listing with given id: " + carListing.getId() + " not found!");
            return;
        }
        database.remove(carListing.getId());
        log.info("Car listing deleted successfully!");
    }

    @Override
    public CarListing findById(Long id) {
        if (database.containsKey(id)) {
            return database.get(id);
        }
        throw new EntityNotFoundException();
    }

    @Override
    public Collection<CarListing> findByMake(String make) {
        return new ArrayList<>();
    }

    @Override
    public Collection<CarListing> findAll() {
        return database.values();
    }
}
