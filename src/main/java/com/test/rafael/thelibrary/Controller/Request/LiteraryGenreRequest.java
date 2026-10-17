package com.test.rafael.thelibrary.Controller.Request;

import jakarta.validation.constraints.NotEmpty;
public record LiteraryGenreRequest(@NotEmpty(message = "Name is required") String name) {
}
