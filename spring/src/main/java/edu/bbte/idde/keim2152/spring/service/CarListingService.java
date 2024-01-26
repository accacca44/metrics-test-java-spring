package edu.bbte.idde.keim2152.spring.service;

import java.util.Collection;

import edu.bbte.idde.keim2152.spring.model.dto.incoming.CarListingIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingDetailedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingReducedDto;

public interface CarListingService {

    CarListingDetailedDto create(CarListingIncomingDto carListingIncomingDto);
    
    CarListingDetailedDto update(Long id, CarListingIncomingDto carListingIncomingDto);

    void delete(Long id, Boolean failOnMissing);

    CarListingDetailedDto findById(Long id);

    Collection<CarListingReducedDto> findAll();

    Collection<CarListingReducedDto> findByMake(String make);


}
