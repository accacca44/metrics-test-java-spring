import { CarListing } from 'src/carlistings/carlistings.entity';
import { BaseEntity } from 'src/model/base.entity';
import { Entity, Column, OneToMany } from 'typeorm';

@Entity()
export class User extends BaseEntity {
  @Column()
  fullName: string;

  @Column()
  email: string;

  @OneToMany(() => CarListing, (carListing) => carListing.user, {
    cascade: true,
    eager: true,
  })
  listings: CarListing[];
}
