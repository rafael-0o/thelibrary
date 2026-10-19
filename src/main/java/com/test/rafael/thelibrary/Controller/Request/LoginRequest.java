package com.test.rafael.thelibrary.Controller.Request;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
    String username,
    String email,
    @NotBlank(message = "Password is required")
    String password
) {
}
