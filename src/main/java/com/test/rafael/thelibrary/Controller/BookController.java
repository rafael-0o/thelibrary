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
import java.util.List;
import java.util.Optional;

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
    public ResponseEntity<List<BookResponse>> getAll(){
        List<BookResponse> books=bookService.getAll()
                .stream()
                .map(BookMapper::toBookResponse)
                .toList();
        return ResponseEntity.ok(books);
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<BookResponse> getById(@PathVariable Long id){
        return bookService.getById(id).map(book -> ResponseEntity.ok(BookMapper.toBookResponse(book)))
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<BookResponse> update(@PathVariable Long id, @Valid @RequestBody BookRequest bookRequest){
        return bookService.update(id,BookMapper.toBook(bookRequest))
                .map(book -> ResponseEntity.ok(BookMapper.toBookResponse(book)))
                .orElse(ResponseEntity.notFound().build());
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
