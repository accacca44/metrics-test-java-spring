import { CarlistingsService } from './carlistings.service';
import { CarListingsReducedDto } from './dto/carlistings.dto.reduced';
import { CarListingsDetailedDto } from './dto/carlistings.dto.detailed';
import {
  Body,
  Controller,
  Delete,
  Get,
  Param,
  ParseIntPipe,
  Post,
  Put,
} from '@nestjs/common';
import { CarListingCreateDto } from './dto/carlistings.dto.create';

@Controller('carlistings')
export class CarlistingController {
  constructor(private readonly carlistingsService: CarlistingsService) {}

  @Get()
  async findAll(): Promise<CarListingsReducedDto[]> {
    const listings = await this.carlistingsService.findAll();
    return listings;
  }

  @Get(':id')
  async findOne(
    @Param('id', ParseIntPipe) id: number,
  ): Promise<CarListingsDetailedDto> {
    return await this.carlistingsService.findOne(id);
  }

  @Post()
  async create(
    @Body() dto: CarListingCreateDto,
  ): Promise<CarListingsDetailedDto> {
    return await this.carlistingsService.create(dto);
  }

  @Put(':id')
  async update(
    @Param('id', ParseIntPipe) id: number,
    @Body() dto: CarListingCreateDto,
  ): Promise<CarListingsDetailedDto> {
    return await this.carlistingsService.update(id, dto);
  }

  @Delete(':id')
  async delete(@Param('id', ParseIntPipe) id: number): Promise<void> {
    return await this.carlistingsService.delete(id);
  }
}
