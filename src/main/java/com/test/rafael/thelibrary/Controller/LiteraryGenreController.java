package com.test.rafael.thelibrary.Controller;

import com.test.rafael.thelibrary.Controller.Request.LiteraryGenreRequest;
import com.test.rafael.thelibrary.Controller.Response.LiteraryGenreResponse;
import com.test.rafael.thelibrary.Entity.LiteraryGenre;
import com.test.rafael.thelibrary.Mapper.LiteraryGenreMapper;
import com.test.rafael.thelibrary.Service.LiteraryGenreService;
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

import static com.test.rafael.thelibrary.Mapper.LiteraryGenreMapper.toLiteraryGenre;
import static com.test.rafael.thelibrary.Mapper.LiteraryGenreMapper.toLiteraryGenreResponse;

@RestController
@RequestMapping("/thelibrary/literarygenre")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Gêneros Literários", description = "CRUD de gêneros literários")
public class LiteraryGenreController {
    private final LiteraryGenreService literaryGenreService;

    @PostMapping("/create")
    @Operation(summary = "Criar gênero literário", description = "Cadastra um novo gênero literário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Gênero criado com sucesso",
                    content = @Content(schema = @Schema(implementation = LiteraryGenreResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content),
            @ApiResponse(responseCode = "401", description = "Não autorizado", content = @Content)
    })
    public ResponseEntity<LiteraryGenreResponse> create(@Valid @RequestBody LiteraryGenreRequest literaryGenreRequest){
        LiteraryGenre newLiteraryGenre = toLiteraryGenre(literaryGenreRequest);
        LiteraryGenre savedLiteraryGenre = literaryGenreService.create(newLiteraryGenre);
        return ResponseEntity.status(HttpStatus.CREATED).body(toLiteraryGenreResponse(savedLiteraryGenre));
    }

    @GetMapping("/get")
    @Operation(summary = "Listar gêneros literários", description = "Lista todos os gêneros literários com paginação")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
            @ApiResponse(responseCode = "401", description = "Não autorizado", content = @Content)
    })
    public ResponseEntity<Page<LiteraryGenreResponse>> getAll(Pageable pageable){
        Page<LiteraryGenreResponse> literaryGenreResponses = literaryGenreService.getAll(pageable)
                .map(literaryGenre -> toLiteraryGenreResponse(literaryGenre));
        return ResponseEntity.ok(literaryGenreResponses);
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "Buscar gênero literário por ID", description = "Retorna um gênero literário pelo seu ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Gênero encontrado",
                    content = @Content(schema = @Schema(implementation = LiteraryGenreResponse.class))),
            @ApiResponse(responseCode = "401", description = "Não autorizado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Gênero não encontrado", content = @Content)
    })
    public ResponseEntity<LiteraryGenreResponse> getById(@PathVariable Long id){
        return literaryGenreService.getById(id)
                .map(literaryGenre-> ResponseEntity.ok(toLiteraryGenreResponse(literaryGenre)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "Atualizar gênero literário", description = "Atualiza os dados de um gênero literário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Gênero atualizado com sucesso",
                    content = @Content(schema = @Schema(implementation = LiteraryGenreResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content),
            @ApiResponse(responseCode = "401", description = "Não autorizado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Gênero não encontrado", content = @Content)
    })
    public ResponseEntity<LiteraryGenreResponse> update(@PathVariable Long id, @Valid @RequestBody LiteraryGenreRequest literaryGenreRequest){
        LiteraryGenre literaryGenre = literaryGenreService.update(id, LiteraryGenreMapper.toLiteraryGenre(literaryGenreRequest));
        return ResponseEntity.ok(LiteraryGenreMapper.toLiteraryGenreResponse(literaryGenre));
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Excluir gênero literário", description = "Remove um gênero literário do sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Gênero excluído com sucesso"),
            @ApiResponse(responseCode = "401", description = "Não autorizado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Gênero não encontrado", content = @Content),
            @ApiResponse(responseCode = "409", description = "Gênero em uso por livros vinculados", content = @Content)
    })
    public ResponseEntity<Void> delete(@PathVariable Long id){
        literaryGenreService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
