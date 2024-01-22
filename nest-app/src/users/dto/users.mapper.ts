import { User } from '../user.entity';
import { UsersCreateDto } from './users.dto.create';
import { UserDetailedDto } from './users.dto.detailed';
import { UserReducedDto } from './users.dto.reduced';

export class UserMapper {
  private static instance: UserMapper;
  private constructor() {}

  public static getInstance(): UserMapper {
    if (!this.instance) {
      this.instance = new UserMapper();
    }
    return this.instance;
  }

  // Single Entities
  public convertDomainToReduced(user: User): UserReducedDto {
    const dto = new UserReducedDto();
    dto.id = user.id;
    dto.fullName = user.fullName;
    return dto;
  }

  public convertDomainToDetailed(user: User): UserDetailedDto {
    const dto = new UserDetailedDto();
    dto.id = user.id;
    dto.fullName = user.fullName;
    dto.email = user.email;
    return dto;
  }

  public convertCreateToDomain(dto: UsersCreateDto): User {
    const user = new User();
    user.email = dto.email;
    user.fullName = dto.fullName;
    return user;
  }

  // List of Entities
  public convertDomainsToReduceds(users: User[]): UserReducedDto[] {
    const dtos = users.map((user) => {
      const dto = new UserReducedDto();
      dto.id = user.id;
      dto.fullName = user.fullName;
      return dto;
    });

    return dtos;
  }
}
