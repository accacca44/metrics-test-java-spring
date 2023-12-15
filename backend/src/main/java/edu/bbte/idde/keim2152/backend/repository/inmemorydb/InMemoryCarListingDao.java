package edu.bbte.idde.keim2152.backend.repository.inmemorydb;

import edu.bbte.idde.keim2152.backend.model.CarListing;
import edu.bbte.idde.keim2152.backend.repository.CarListingDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryCarListingDao implements CarListingDao {
    private static final Logger logger = LoggerFactory.getLogger(CarListingDao.class);
    private final Map<Long, CarListing> database = new ConcurrentHashMap<>();
    private final AtomicLong lastId = new AtomicLong(1L);

    @Override
    public CarListing create(CarListing carListing) {
        Long currentId = lastId.getAndIncrement();

        if (findById(currentId) != null) {
            logger.error("Car listing already exists with the same id: " + currentId);
        }

        carListing.setId(currentId);
        database.put(currentId, carListing);
        logger.info("Database updated with new a new car listing: " + carListing);
        return carListing;
    }

    @Override
    public CarListing update(CarListing carListing) {
        if (findById(carListing.getId()) == null) {
            return null;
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
        logger.info("Car listing updated successfully!");
        return newCarListing;
    }

    @Override
    public void delete(CarListing carListing) {
        if (findById(carListing.getId()) == null) {
            logger.error("Car listing with given id: " + carListing.getId() + " not found!");
            return;
        }
        database.remove(carListing.getId());
        logger.info("Car listing deleted successfully!");
    }

    @Override
    public CarListing findById(Long id) {
        if (database.containsKey(id)) {
            return database.get(id);
        }
        return null;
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
