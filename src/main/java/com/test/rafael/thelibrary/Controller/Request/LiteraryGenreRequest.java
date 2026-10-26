package com.test.rafael.thelibrary.Controller.Request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Dados para criação/atualização de gênero literário")
public record LiteraryGenreRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 50, message = "Name must be at most 50 characters")
        @Schema(description = "Nome do gênero literário", example = "Romance")
        String name
) {
}

