package edu.bbte.idde.keim2152.spring.mapper;

import org.mapstruct.Mapper;
import java.util.Collection;

import edu.bbte.idde.keim2152.spring.model.domain.CarListing;
import edu.bbte.idde.keim2152.spring.model.dto.incoming.CarListingIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingDetailedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingReducedDto;

@Mapper(componentModel = "spring")
public interface CarListingMapper {
    CarListing carListingIncomingToDomain(CarListingIncomingDto carListingDto);

    CarListingDetailedDto domainToDetailedOutgoing(CarListing carListing);

    CarListingReducedDto domainToReducedOutgoing(CarListing carListing);

    Collection<CarListingReducedDto> domainsToReducedOutgoings(Collection<CarListing> carListings);
}
