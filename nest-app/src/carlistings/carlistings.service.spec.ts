import { Test, TestingModule } from '@nestjs/testing';
import { CarlistingsService } from './carlistings.service';

describe('CarlistingsService', () => {
  let service: CarlistingsService;

  beforeEach(async () => {
    const module: TestingModule = await Test.createTestingModule({
      providers: [CarlistingsService],
    }).compile();

    service = module.get<CarlistingsService>(CarlistingsService);
  });

  it('should be defined', () => {
    expect(service).toBeDefined();
  });
});
