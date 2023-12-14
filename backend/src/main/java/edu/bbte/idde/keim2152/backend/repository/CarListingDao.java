package edu.bbte.idde.keim2152.backend.repository;

import edu.bbte.idde.keim2152.backend.model.CarListing;

import java.util.Collection;

public interface CarListingDao extends AbstractDao<CarListing> {
    Collection<CarListing> findByMake(String make);

}
