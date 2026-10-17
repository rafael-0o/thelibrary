CREATE TABLE tb_book(
    id serial PRIMARY KEY ,
    name varchar(100) NOT NULL,
    synopsis varchar(200),
    release_date date,
    rating numeric,
    created_at timestamp,
    updated_at timestamp
)