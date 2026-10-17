package com.test.rafael.thelibrary.Service;

import com.test.rafael.thelibrary.Entity.Book;
import com.test.rafael.thelibrary.Entity.LiteraryGenre;
import com.test.rafael.thelibrary.Repository.BookRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final LiteraryGenreService literaryGenreService;

    public List<Book> getAll(){
        return bookRepository.findAll();
    }
    public Book create(Book book){
        book.setLiteraryGenre(this.findLiteraryGenre(book.getLiteraryGenre()));
        return bookRepository.save(book);
    }
    public Optional<Book> getById(Long id){
        return bookRepository.findById(id);
    }
    public void delete(Long id){
        bookRepository.deleteById(id);
    }
    @Transactional
    public Optional<Book> update(Long id, Book updatedBook){
        Optional<Book> optBook = bookRepository.findById(id);
        if(optBook.isPresent()){

            List<LiteraryGenre> literaryGenres = updatedBook.getLiteraryGenre();
            Book book = optBook.get();
            book.setName(updatedBook.getName());
            book.setRating(updatedBook.getRating());
            book.setSynopsis(updatedBook.getSynopsis());
            book.setReleaseDate(updatedBook.getReleaseDate());
            book.getLiteraryGenre().clear();
            book.getLiteraryGenre().addAll(literaryGenres);
            return Optional.of(book);
        }
        return Optional.empty();
    }
    private List<LiteraryGenre>findLiteraryGenre(List<LiteraryGenre> literaryGenreList){
        List<LiteraryGenre> literaryGenreSaved= new ArrayList<>();
        literaryGenreList.forEach(literaryGenre -> literaryGenreService.getById(literaryGenre.getId())
                .ifPresent(literaryGenrePresent->literaryGenreSaved.add(literaryGenrePresent) ));
        return literaryGenreSaved;

    }
}
