CREATE TABLE tb_user(
    id serial PRIMARY KEY,
    name varchar(100) NOT NULL UNIQUE,
    password varchar(100) NOT NULL,
    email varchar(100) NOT NULL UNIQUE,
    created_at timestamp,
    updated_at timestamp
)