package com.test.rafael.thelibrary.Controller.Request;

import lombok.Builder;

@Builder
public record UserRequest(
    String username,
    String email,
    String password
) {
    
}
