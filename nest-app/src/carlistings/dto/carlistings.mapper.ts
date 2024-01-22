import { CarListing } from '../carlistings.entity';
import { CarListingCreateDto } from './carlistings.dto.create';
import { CarListingsDetailedDto } from './carlistings.dto.detailed';
import { CarListingsReducedDto } from './carlistings.dto.reduced';
import { UserCarListingCreateDto } from './users.carlistings.dto.create';

export class CarListingMapper {
  private static instance: CarListingMapper;
  private constructor() {}

  public static getInstance(): CarListingMapper {
    if (!this.instance) {
      this.instance = new CarListingMapper();
    }
    return this.instance;
  }

  // Single Entities
  public convertDomainToReduced(listing: CarListing): CarListingsReducedDto {
    const dto = new CarListingsReducedDto();
    dto.id = listing.id;
    dto.make = listing.make;
    dto.model = listing.model;
    dto.price = listing.price;
    return dto;
  }

  public convertDomainToDetailed(listing: CarListing): CarListingsDetailedDto {
    const dto = new CarListingsDetailedDto();
    dto.id = listing.id;
    dto.make = listing.make;
    dto.model = listing.model;
    dto.price = listing.price;
    dto.mileage = listing.mileage;
    return dto;
  }

  public convertCreateToDomain(dto: CarListingCreateDto): CarListing {
    const carListing = new CarListing();
    carListing.make = dto.make;
    carListing.model = dto.model;
    carListing.price = dto.price;
    carListing.mileage = dto.mileage;
    carListing.userId = dto.userId;
    return carListing;
  }

  public convertUsersToDomain(dto: UserCarListingCreateDto, userId: number) {
    const carListing = new CarListing();
    carListing.make = dto.make;
    carListing.model = dto.model;
    carListing.price = dto.price;
    carListing.mileage = dto.mileage;
    carListing.userId = userId;
    return carListing;
  }

  // List of Entities
  public convertDomainsToReduceds(
    listings: CarListing[],
  ): CarListingsReducedDto[] {
    const dtos = listings.map((listing) =>
      this.convertDomainToReduced(listing),
    );

    return dtos;
  }
}
