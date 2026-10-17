CREATE TABLE tb_user(
    id serial PRIMARY KEY,
    username varchar(100) NOT NULL,
    password varchar(100) NOT NULL,
    email varchar(100) NOT NULL,
    created_at timestamp,
    updated_at timestamp
)