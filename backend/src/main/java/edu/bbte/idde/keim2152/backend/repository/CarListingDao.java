package edu.bbte.idde.keim2152.backend.repository;

import edu.bbte.idde.keim2152.backend.dto.IncomingCarListingDTO;
import edu.bbte.idde.keim2152.backend.model.CarListing;

import java.util.Collection;

public interface CarListingDao {
    CarListing create(CarListing carListing);

    CarListing update(IncomingCarListingDTO carListingDTO, Long id);

    void deleteById(Long id);

    CarListing findById(Long id);

    Collection<CarListing> findAll();

}
