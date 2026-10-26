package com.test.rafael.thelibrary.Controller.Response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
@Schema(description = "Resposta com dados do usuário")
public record UserResponse(
    @Schema(description = "ID do usuário", example = "1")
    Long id,
    @Schema(description = "Nome de exibição do usuário", example = "João Silva")
    String name,
    @Schema(description = "Email do usuário", example = "joao.silva@email.com")
    String email
) {}
