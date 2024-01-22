import {
  Controller,
  Get,
  Delete,
  Post,
  ParseIntPipe,
  Param,
  Body,
} from '@nestjs/common';
import { CarlistingsService } from 'src/carlistings/carlistings.service';
import { CarListingsDetailedDto } from 'src/carlistings/dto/carlistings.dto.detailed';
import { CarListingsReducedDto } from 'src/carlistings/dto/carlistings.dto.reduced';
import { UserCarListingCreateDto } from 'src/carlistings/dto/users.carlistings.dto.create';

@Controller('users/:userId/carlistings')
export class UserCarlistingController {
  constructor(private readonly carlistingsService: CarlistingsService) {}

  @Get()
  async findAll(
    @Param('userId', ParseIntPipe) userId: number,
  ): Promise<CarListingsReducedDto[]> {
    const listings = await this.carlistingsService.findAllByUserId(userId);
    return listings;
  }

  @Post()
  async create(
    @Param('userId', ParseIntPipe) userId: number,
    @Body() dto: UserCarListingCreateDto,
  ): Promise<CarListingsDetailedDto> {
    return await this.carlistingsService.createByUserId(userId, dto);
  }

  @Delete(':id')
  async delete(
    @Param('userId', ParseIntPipe) userId: number,
    @Param('id', ParseIntPipe) id: number,
  ): Promise<void> {
    return await this.carlistingsService.deleteByUserId(userId, id);
  }
}
