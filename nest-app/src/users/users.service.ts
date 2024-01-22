import { Injectable, NotFoundException } from '@nestjs/common';
import { InjectRepository } from '@nestjs/typeorm';
import { Repository } from 'typeorm';
import { User } from './user.entity';
import { UserReducedDto } from './dto/users.dto.reduced';
import { UserMapper } from './dto/users.mapper';
import { UserDetailedDto } from './dto/users.dto.detailed';
import { UsersCreateDto } from './dto/users.dto.create';

@Injectable()
export class UsersService {
  private userMapper: UserMapper = UserMapper.getInstance();

  constructor(
    @InjectRepository(User) private readonly userRepository: Repository<User>,
  ) {}

  async findAll(): Promise<UserReducedDto[]> {
    const users = await this.userRepository.find();
    return this.userMapper.convertDomainsToReduceds(users);
  }

  async findOne(id: number): Promise<UserDetailedDto> {
    const user = await this.userRepository.findOne({ where: { id } });
    if (!user) {
      throw new NotFoundException('User not found');
    }
    return this.userMapper.convertDomainToDetailed(user);
  }

  async create(dto: UsersCreateDto): Promise<UserDetailedDto> {
    const newuser = await this.userRepository.save(
      this.userMapper.convertCreateToDomain(dto),
    );
    return this.userMapper.convertDomainToDetailed(newuser);
  }

  async update(id: number, dto: UsersCreateDto): Promise<UserDetailedDto> {
    const userById = await this.userRepository.findOne({ where: { id } });
    if (!userById) {
      throw new NotFoundException('User not found');
    }

    await this.userRepository.update(
      id,
      this.userMapper.convertCreateToDomain(dto),
    );
    const founduser = await this.userRepository.findOne({ where: { id } });
    return this.userMapper.convertDomainToDetailed(founduser);
  }

  async delete(id: number): Promise<void> {
    const userById = await this.userRepository.findOne({ where: { id } });
    if (!userById) {
      throw new NotFoundException('User not found');
    }

    await this.userRepository.delete(id);
  }
}
