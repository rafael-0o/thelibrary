CREATE TABLE tb_book_literarygenre(
    book_id  INTEGER,
    literarygenre_id INTEGER,
    CONSTRAINT fk__book__literarygenre__book FOREIGN KEY(book_id) REFERENCES tb_book(id),
    CONSTRAINT fk__book__literarygenre__literarygenre FOREIGN KEY (literarygenre_id) REFERENCES tb_literary_genre(id)
)