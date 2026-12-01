create table cart (
    id serial primary key,
    customer_id int not null,
    book_id int not null,
    quantity int not null,
    total_price decimal(10, 2) not null,
    created_at timestamp default current_timestamp,
    updated_at timestamp default current_timestamp
);
