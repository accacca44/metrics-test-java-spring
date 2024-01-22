import { IsNotEmpty } from 'class-validator';

export class UsersCreateDto {
  @IsNotEmpty()
  fullName: string;
  @IsNotEmpty()
  email: string;
}
