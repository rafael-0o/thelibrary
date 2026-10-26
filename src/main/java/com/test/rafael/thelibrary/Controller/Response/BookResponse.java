package com.test.rafael.thelibrary.Controller.Response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
@Schema(description = "Resposta com dados do livro")
public record BookResponse(
        @Schema(description = "ID do livro", example = "1")
        Long id,
        @Schema(description = "Nome do livro", example = "Dom Casmurro")
        String name,
        @Schema(description = "Sinopse do livro")
        String synopsis,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
        @Schema(description = "Data de lançamento", example = "01/01/1899")
        LocalDate releaseDate,
        @Schema(description = "Avaliação do livro (0-5)", example = "5.0")
        double rating,
        @Schema(description = "Gêneros literários")
        List<LiteraryGenreResponse> literaryGenres
) {
}
