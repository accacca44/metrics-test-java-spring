import { TypeOrmModule } from '@nestjs/typeorm';
import { CarListing } from './carlistings.entity';
import { CarlistingController } from './carlistings.controller';
import { CarlistingsService } from './carlistings.service';
import { Module } from '@nestjs/common';
import { UserCarlistingController } from 'src/users/userCarListings/users.carlistings.controller';
import { UsersService } from 'src/users/users.service';
import { User } from 'src/users/user.entity';

@Module({
  imports: [TypeOrmModule.forFeature([CarListing, User])],
  controllers: [CarlistingController, UserCarlistingController],
  providers: [CarlistingsService, UsersService],
})
export class CarListingsModule {}
