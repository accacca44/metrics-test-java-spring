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
import { UsersService } from './users.service';
import { UserReducedDto } from './dto/users.dto.reduced';
import { UserDetailedDto } from './dto/users.dto.detailed';
import { UsersCreateDto } from './dto/users.dto.create';

@Controller('users')
export class UsersController {
  constructor(private readonly usersService: UsersService) {}

  @Get()
  async findAll(): Promise<UserReducedDto[]> {
    const users = await this.usersService.findAll();
    return users;
  }

  @Get(':id')
  async findOne(
    @Param('id', ParseIntPipe) id: number,
  ): Promise<UserDetailedDto> {
    return await this.usersService.findOne(id);
  }

  @Post()
  async create(@Body() dto: UsersCreateDto): Promise<UserDetailedDto> {
    return await this.usersService.create(dto);
  }

  @Put(':id')
  async update(
    @Param('id', ParseIntPipe) id: number,
    @Body() dto: UsersCreateDto,
  ): Promise<UserDetailedDto> {
    return await this.usersService.update(id, dto);
  }

  @Delete(':id')
  async delete(@Param('id', ParseIntPipe) id: number): Promise<void> {
    return await this.usersService.delete(id);
  }
}
