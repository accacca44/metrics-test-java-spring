create table users (
     id serial primary key,
     full_name varchar(255),
     email varchar(255)
);

create table cars (
      id serial primary key,
      make varchar(255),
      model varchar(255),
      price integer,
      mileage integer,
      year_of_manufacture integer,
      phone_number varchar(32),
      user_id integer references users(id)
);

select * from users;
select * from cars;