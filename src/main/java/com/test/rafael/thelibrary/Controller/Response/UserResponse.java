package com.test.rafael.thelibrary.Controller.Response;

import lombok.Builder;

@Builder
public record UserResponse(
    Long id,
    String username,
    String email
) {}
