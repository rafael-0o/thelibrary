CREATE TABLE user_books(
    user_id INTEGER,
    book_id INTEGER,
    CONSTRAINT fk__user__book__user FOREIGN KEY(user_id) REFERENCES tb_user(id),
    CONSTRAINT  fk__user__book__book FOREIGN KEY(book_id) REFERENCES tb_book(id)
)