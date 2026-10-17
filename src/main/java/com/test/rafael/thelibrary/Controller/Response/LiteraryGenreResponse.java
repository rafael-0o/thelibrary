package com.test.rafael.thelibrary.Controller.Response;

import lombok.Builder;

@Builder
public record LiteraryGenreResponse(
        Long id,
        String name
) {
}
