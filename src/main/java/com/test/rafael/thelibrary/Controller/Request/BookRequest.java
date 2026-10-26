package com.test.rafael.thelibrary.Controller.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;

@Schema(description = "Dados para criação/atualização de livro")
public record BookRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name must be at most 100 characters")
        @Schema(description = "Nome do livro", example = "Dom Casmurro")
        String name,
        @NotBlank(message = "Synopsis is required")
        @Size(max = 550, message = "Synopsis must be at most 550 characters")
        @Schema(description = "Sinopse do livro", example = "Romance machadiano que narra as desventuras de Bentinho e Capitu.")
        String synopsis,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
        @PastOrPresent(message = "Release date cannot be in the future")
        @Schema(description = "Data de lançamento", example = "01/01/1899")
        LocalDate releaseDate,
        @DecimalMin(value = "0.0", message = "Rating must be between 0 and 5")
        @DecimalMax(value = "5.0", message = "Rating must be between 0 and 5")
        @Schema(description = "Avaliação do livro (0-5)", example = "5.0")
        double rating,
        @NotEmpty(message = "LiteraryGenre is required")
        @Schema(description = "Lista de IDs dos gêneros literários")
        List<Long> literaryGenre
) {
}
