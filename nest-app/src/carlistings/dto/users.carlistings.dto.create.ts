import { IsNotEmpty, IsNumber } from 'class-validator';

export class UserCarListingCreateDto {
  @IsNotEmpty()
  make: string;
  @IsNotEmpty()
  model: string;
  @IsNumber()
  price: number;
  @IsNumber()
  mileage: number;
}
