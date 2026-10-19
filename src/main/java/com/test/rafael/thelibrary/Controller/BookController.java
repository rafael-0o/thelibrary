package com.test.rafael.thelibrary.Controller;

import com.test.rafael.thelibrary.Controller.Request.BookRequest;
import com.test.rafael.thelibrary.Controller.Response.BookResponse;
import com.test.rafael.thelibrary.Entity.Book;
import com.test.rafael.thelibrary.Mapper.BookMapper;
import com.test.rafael.thelibrary.Service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequiredArgsConstructor
@RequestMapping("/thelibrary/book")
public class BookController {
    private final BookService bookService;

    @PostMapping("/create")
    public ResponseEntity<BookResponse> create(@Valid @RequestBody BookRequest bookRequest){
        Book newBook = BookMapper.toBook(bookRequest);
        Book savedBook = bookService.create(newBook);
        return ResponseEntity.status(HttpStatus.CREATED).body(BookMapper.toBookResponse(savedBook));

    }

    @GetMapping("/get")
    public ResponseEntity<Page<BookResponse>> getAll(Pageable pageable){
        Page<BookResponse> books = bookService.getAll(pageable)
                .map(BookMapper::toBookResponse);
        return ResponseEntity.ok(books);
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<BookResponse> getById(@PathVariable Long id){
        return bookService.getById(id).map(book -> ResponseEntity.ok(BookMapper.toBookResponse(book)))
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<BookResponse> update(@PathVariable Long id, @Valid @RequestBody BookRequest bookRequest){
        Book book = bookService.update(id, BookMapper.toBook(bookRequest));
        return ResponseEntity.ok(BookMapper.toBookResponse(book));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        Optional<Book> optionalBook = bookService.getById(id);
        if(optionalBook.isPresent()){
            bookService.delete(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
