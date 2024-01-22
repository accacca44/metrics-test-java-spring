import { Test, TestingModule } from '@nestjs/testing';
import { CarlistingsController } from './carlistings.controller';

describe('CarlistingsController', () => {
  let controller: CarlistingsController;

  beforeEach(async () => {
    const module: TestingModule = await Test.createTestingModule({
      controllers: [CarlistingsController],
    }).compile();

    controller = module.get<CarlistingsController>(CarlistingsController);
  });

  it('should be defined', () => {
    expect(controller).toBeDefined();
  });
});
