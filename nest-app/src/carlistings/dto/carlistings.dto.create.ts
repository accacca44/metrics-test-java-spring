import { IsNotEmpty, IsNumber } from 'class-validator';

export class CarListingCreateDto {
  @IsNotEmpty()
  make: string;
  @IsNotEmpty()
  model: string;
  @IsNumber()
  price: number;
  @IsNumber()
  mileage: number;
  @IsNumber()
  userId: number;
}
