package edu.bbte.idde.keim2152.spring.repository.impl.jpa;

import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;

import edu.bbte.idde.keim2152.spring.model.domain.CarListing;

@Repository
@Profile({"jpa"})
public interface JpaCarListingDao extends JpaRepository<CarListing, Long> {
    Collection<CarListing> findAllByMake(String make);
}
