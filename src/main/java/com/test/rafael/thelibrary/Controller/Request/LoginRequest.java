package com.test.rafael.thelibrary.Controller.Request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Dados para autenticação")
public record LoginRequest(
        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        @Schema(description = "Email do usuário", example = "joao.silva@email.com")
        String email,
        @NotBlank(message = "Password is required")
        @Schema(description = "Senha do usuário", example = "senha123")
        String password
) {
}
