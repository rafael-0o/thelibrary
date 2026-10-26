package com.test.rafael.thelibrary.Controller.Response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
@Schema(description = "Resposta com dados do gênero literário")
public record LiteraryGenreResponse(
        @Schema(description = "ID do gênero literário", example = "1")
        Long id,
        @Schema(description = "Nome do gênero literário", example = "Romance")
        String name
) {
}
