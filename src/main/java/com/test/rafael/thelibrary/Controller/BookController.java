package com.test.rafael.thelibrary.Controller;

import com.test.rafael.thelibrary.Controller.Request.BookRequest;
import com.test.rafael.thelibrary.Controller.Response.BookResponse;
import com.test.rafael.thelibrary.Entity.Book;
import com.test.rafael.thelibrary.Mapper.BookMapper;
import com.test.rafael.thelibrary.Service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequiredArgsConstructor
@RequestMapping("/thelibrary/book")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Livros", description = "CRUD de livros")
public class BookController {
    private final BookService bookService;

    @PostMapping("/create")
    @Operation(summary = "Criar livro", description = "Cadastra um novo livro")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Livro criado com sucesso",
                    content = @Content(schema = @Schema(implementation = BookResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content),
            @ApiResponse(responseCode = "401", description = "Não autorizado", content = @Content)
    })
    public ResponseEntity<BookResponse> create(@Valid @RequestBody BookRequest bookRequest){
        Book newBook = BookMapper.toBook(bookRequest);
        Book savedBook = bookService.create(newBook);
        return ResponseEntity.status(HttpStatus.CREATED).body(BookMapper.toBookResponse(savedBook));

    }

    @GetMapping("/get")
    @Operation(summary = "Listar livros", description = "Lista todos os livros com paginação")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
            @ApiResponse(responseCode = "401", description = "Não autorizado", content = @Content)
    })
    public ResponseEntity<Page<BookResponse>> getAll(Pageable pageable){
        Page<BookResponse> books = bookService.getAll(pageable)
                .map(BookMapper::toBookResponse);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "Buscar livro por ID", description = "Retorna um livro pelo seu ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Livro encontrado",
                    content = @Content(schema = @Schema(implementation = BookResponse.class))),
            @ApiResponse(responseCode = "401", description = "Não autorizado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Livro não encontrado", content = @Content)
    })
    public ResponseEntity<BookResponse> getById(@PathVariable Long id){
        return bookService.getById(id).map(book -> ResponseEntity.ok(BookMapper.toBookResponse(book)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "Atualizar livro", description = "Atualiza os dados de um livro")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Livro atualizado com sucesso",
                    content = @Content(schema = @Schema(implementation = BookResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content),
            @ApiResponse(responseCode = "401", description = "Não autorizado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Livro não encontrado", content = @Content)
    })
    public ResponseEntity<BookResponse> update(@PathVariable Long id, @Valid @RequestBody BookRequest bookRequest){
        Book book = bookService.update(id, BookMapper.toBook(bookRequest));
        return ResponseEntity.ok(BookMapper.toBookResponse(book));
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Excluir livro", description = "Remove um livro do sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Livro excluído com sucesso"),
            @ApiResponse(responseCode = "401", description = "Não autorizado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Livro não encontrado", content = @Content)
    })
    public ResponseEntity<Void> delete(@PathVariable Long id){
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
