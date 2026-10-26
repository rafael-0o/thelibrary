package com.test.rafael.thelibrary.Service;

import com.test.rafael.thelibrary.Entity.Book;
import com.test.rafael.thelibrary.Entity.LiteraryGenre;
import com.test.rafael.thelibrary.Exception.BookInUseException;
import com.test.rafael.thelibrary.Exception.BookNotFoundException;
import com.test.rafael.thelibrary.Repository.BookRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final LiteraryGenreService literaryGenreService;

    public Page<Book> getAll(Pageable pageable){
        return bookRepository.findAll(pageable);
    }
    public Book create(Book book){
        book.setLiteraryGenre(this.findLiteraryGenre(book.getLiteraryGenre()));
        return bookRepository.save(book);
    }
    public Optional<Book> getById(Long id){
        return bookRepository.findById(id);
    }
    @Transactional 
    public void delete(Long id){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Livro não encontrado com id: " + id));
        book.getLiteraryGenre().clear();
        bookRepository.delete(book);
    }
    @Transactional
    public Book update(Long id, Book updatedBook){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Livro não encontrado com id: " + id));

        List<LiteraryGenre> literaryGenres = updatedBook.getLiteraryGenre();
        book.setName(updatedBook.getName());
        book.setRating(updatedBook.getRating());
        book.setSynopsis(updatedBook.getSynopsis());
        book.setReleaseDate(updatedBook.getReleaseDate());
        book.getLiteraryGenre().clear();
        book.getLiteraryGenre().addAll(literaryGenres);
        return book;
    }
    private List<LiteraryGenre>findLiteraryGenre(List<LiteraryGenre> literaryGenreList){
        List<LiteraryGenre> literaryGenreSaved= new ArrayList<>();
        literaryGenreList.forEach(literaryGenre -> literaryGenreService.getById(literaryGenre.getId())
                .ifPresent(literaryGenrePresent->literaryGenreSaved.add(literaryGenrePresent) ));
        return literaryGenreSaved;

    }
}
