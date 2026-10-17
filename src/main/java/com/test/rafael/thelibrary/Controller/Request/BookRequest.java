package com.test.rafael.thelibrary.Controller.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.test.rafael.thelibrary.Entity.LiteraryGenre;
import jakarta.validation.constraints.NotEmpty;
import java.time.LocalDate;
import java.util.List;

public record BookRequest(
                          @NotEmpty(message = "Name is required")String name,
                          @NotEmpty(message = "Synopsis is required")String synopsis,
                          @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
                          LocalDate releaseDate,
                          double rating,
                          List<Long> literaryGenre
) {
}
