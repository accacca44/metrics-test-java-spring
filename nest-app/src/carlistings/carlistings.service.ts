import {
  HttpException,
  HttpStatus,
  Injectable,
  NotFoundException,
} from '@nestjs/common';
import { CarListingMapper } from './dto/carlistings.mapper';
import { CarListing } from './carlistings.entity';
import { InjectRepository } from '@nestjs/typeorm';
import { Repository } from 'typeorm';
import { CarListingsReducedDto } from './dto/carlistings.dto.reduced';
import { CarListingsDetailedDto } from './dto/carlistings.dto.detailed';
import { CarListingCreateDto } from './dto/carlistings.dto.create';
import { User } from 'src/users/user.entity';
import { UserCarListingCreateDto } from './dto/users.carlistings.dto.create';

@Injectable()
export class CarlistingsService {
  private mapper: CarListingMapper = CarListingMapper.getInstance();

  constructor(
    @InjectRepository(CarListing)
    private readonly repository: Repository<CarListing>,
    @InjectRepository(User)
    private readonly userRepository: Repository<User>,
  ) {}

  async findAll(): Promise<CarListingsReducedDto[]> {
    const listings = await this.repository.find();
    return this.mapper.convertDomainsToReduceds(listings);
  }

  async findOne(id: number): Promise<CarListingsDetailedDto> {
    const listing = await this.repository.findOne({ where: { id } });
    if (!listing) {
      throw new NotFoundException('Listing not found');
    }
    return this.mapper.convertDomainToDetailed(listing);
  }

  async create(dto: CarListingCreateDto): Promise<CarListingsDetailedDto> {
    try {
      const newlisting = await this.repository.save(
        this.mapper.convertCreateToDomain(dto),
      );
      return this.mapper.convertDomainToDetailed(newlisting);
    } catch (error) {
      throw new HttpException('User does not exist!', HttpStatus.NOT_FOUND);
    }
  }

  async update(
    id: number,
    dto: CarListingCreateDto,
  ): Promise<CarListingsDetailedDto> {
    try {
      const listingById = await this.repository.findOne({ where: { id } });
      if (!listingById) {
        throw new NotFoundException('Listing not found');
      }

      await this.repository.update(id, this.mapper.convertCreateToDomain(dto));
      const newlisting = await this.repository.findOne({ where: { id } });
      return this.mapper.convertDomainToDetailed(newlisting);
    } catch (error) {
      throw new HttpException('User does not exist!', HttpStatus.NOT_FOUND);
    }
  }

  async delete(id: number): Promise<void> {
    const userById = await this.repository.findOne({ where: { id } });
    if (!userById) {
      throw new NotFoundException('User not found');
    }

    await this.repository.delete(id);
  }

  async deleteByUserId(userId: number, id: number): Promise<void> {
    const user = await this.userRepository.findOne({ where: { id: userId } });
    if (!user) {
      throw new NotFoundException('User not found!');
    }

    const listing = await this.repository.findOne({ where: { id } });
    if (!listing) {
      throw new NotFoundException('Carlisting not found!');
    }

    await this.repository.delete(id);
  }

  async createByUserId(
    userId: number,
    dto: UserCarListingCreateDto,
  ): Promise<CarListingsDetailedDto> {
    const user = await this.userRepository.findOne({ where: { id: userId } });
    if (!user) {
      throw new NotFoundException('User not found!');
    }

    try {
      const newlisting = await this.repository.save(
        this.mapper.convertUsersToDomain(dto, userId),
      );
      return this.mapper.convertDomainToDetailed(newlisting);
    } catch (error) {
      throw new HttpException('User does not exist!', HttpStatus.NOT_FOUND);
    }
  }

  async findAllByUserId(userId: number) {
    const user = await this.userRepository.findOne({ where: { id: userId } });
    if (!user) {
      throw new NotFoundException('User not found!');
    }

    const listings = await this.repository.find({ where: { userId } });
    return this.mapper.convertDomainsToReduceds(listings);
  }
}
