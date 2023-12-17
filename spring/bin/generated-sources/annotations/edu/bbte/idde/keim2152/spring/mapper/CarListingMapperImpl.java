package edu.bbte.idde.keim2152.spring.mapper;

import edu.bbte.idde.keim2152.spring.model.domain.CarListing;
import edu.bbte.idde.keim2152.spring.model.dto.incoming.CarListingIncomingDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingDetailedDto;
import edu.bbte.idde.keim2152.spring.model.dto.outgoing.CarListingReducedDto;
import java.util.ArrayList;
import java.util.Collection;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-12-17T23:15:29+0200",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.36.0.v20231114-0937, environment: Java 17.0.9 (Eclipse Adoptium)"
)
@Component
public class CarListingMapperImpl implements CarListingMapper {

    @Override
    public CarListing carListingIncomingToDomain(CarListingIncomingDto carListingDto) {
        if ( carListingDto == null ) {
            return null;
        }

        CarListing carListing = new CarListing();

        carListing.setMake( carListingDto.getMake() );
        carListing.setMileage( carListingDto.getMileage() );
        carListing.setModel( carListingDto.getModel() );
        carListing.setPhoneNumber( carListingDto.getPhoneNumber() );
        carListing.setPrice( carListingDto.getPrice() );
        carListing.setYearOfManufacture( carListingDto.getYearOfManufacture() );

        return carListing;
    }

    @Override
    public CarListingDetailedDto domainToDetailedOutgoing(CarListing carListing) {
        if ( carListing == null ) {
            return null;
        }

        CarListingDetailedDto carListingDetailedDto = new CarListingDetailedDto();

        carListingDetailedDto.setId( carListing.getId() );
        carListingDetailedDto.setMake( carListing.getMake() );
        carListingDetailedDto.setMileage( carListing.getMileage() );
        carListingDetailedDto.setModel( carListing.getModel() );
        carListingDetailedDto.setPhoneNumber( carListing.getPhoneNumber() );
        carListingDetailedDto.setPrice( carListing.getPrice() );
        carListingDetailedDto.setYearOfManufacture( carListing.getYearOfManufacture() );

        return carListingDetailedDto;
    }

    @Override
    public CarListingReducedDto domainToReducedOutgoing(CarListing carListing) {
        if ( carListing == null ) {
            return null;
        }

        CarListingReducedDto carListingReducedDto = new CarListingReducedDto();

        carListingReducedDto.setId( carListing.getId() );
        carListingReducedDto.setMake( carListing.getMake() );
        carListingReducedDto.setModel( carListing.getModel() );
        carListingReducedDto.setPrice( carListing.getPrice() );

        return carListingReducedDto;
    }

    @Override
    public Collection<CarListingReducedDto> domainsToReducedOutgoings(Collection<CarListing> carListings) {
        if ( carListings == null ) {
            return null;
        }

        Collection<CarListingReducedDto> collection = new ArrayList<CarListingReducedDto>( carListings.size() );
        for ( CarListing carListing : carListings ) {
            collection.add( domainToReducedOutgoing( carListing ) );
        }

        return collection;
    }
}
