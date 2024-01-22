import { BaseEntity } from 'src/model/base.entity';
import { User } from 'src/users/user.entity';
import { Column, Entity, ManyToOne } from 'typeorm';

@Entity()
export class CarListing extends BaseEntity {
  @Column()
  make: string;
  @Column()
  model: string;
  @Column()
  price: number;
  @Column()
  mileage: number;
  @Column()
  userId: number;

  @ManyToOne(() => User, (user) => user.listings, {
    onDelete: 'CASCADE',
    onUpdate: 'CASCADE',
  })
  user: User;
}
