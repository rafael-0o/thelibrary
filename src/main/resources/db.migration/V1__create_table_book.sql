CREATE TABLE tb_books(
    id serial PRIMARY KEY ,
    name varchar(100) NOT NULL,
    synopsis varchar(100) NOT NULL,
    release_date date,
    rating numeric,
    created_at timestamp,
    updated_at timestamp,

)