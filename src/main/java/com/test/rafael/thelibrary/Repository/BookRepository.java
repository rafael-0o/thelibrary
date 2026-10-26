package com.test.rafael.thelibrary.Repository;

import com.test.rafael.thelibrary.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    @Query("SELECT COUNT(g) FROM Book b JOIN b.literaryGenre g WHERE b.id = :bookId")
    long countLiteraryGenreByBookId(@Param("bookId") Long bookId);

    @Query("SELECT COUNT(b) FROM Book b JOIN b.literaryGenre g WHERE g.id = :genreId")
    long countBookByLiteraryGenreId(@Param("genreId") Long genreId);
}
