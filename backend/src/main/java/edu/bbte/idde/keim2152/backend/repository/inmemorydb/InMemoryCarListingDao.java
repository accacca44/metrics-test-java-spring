package edu.bbte.idde.keim2152.backend.repository.inmemorydb;

import edu.bbte.idde.keim2152.backend.dto.IncomingCarListingDTO;
import edu.bbte.idde.keim2152.backend.model.CarListing;
import edu.bbte.idde.keim2152.backend.repository.CarListingDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
        carListing.setId(currentId);

        if (findById(currentId) != null) {
            logger.error("Car listing already exists with the same id: " + currentId);
        }

        database.put(currentId, carListing);
        logger.info("Database updated with new a new car listing: " + carListing);
        return carListing;
    }

    @Override
    public CarListing update(IncomingCarListingDTO carListingDTO, Long id) {
        if (findById(id) == null) {
            return null;
        }

        CarListing newCarListing = new CarListing(
                carListingDTO.getMake(),
                carListingDTO.getModel(),
                carListingDTO.getPrice(),
                carListingDTO.getMileage(),
                carListingDTO.getYearOfManufacture(),
                carListingDTO.getPhoneNumber()
        );

        newCarListing.setId(id);

        database.replace(id, newCarListing);
        logger.info("Car listing updated successfully!");
        return newCarListing;
    }

    @Override
    public void deleteById(Long id) {
        if (findById(id) == null) {
            logger.error("Car listing with given id: " + id + " not found!");
            return;
        }
        database.remove(id);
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
    public Collection<CarListing> findAll() {
        return database.values();
    }
}
