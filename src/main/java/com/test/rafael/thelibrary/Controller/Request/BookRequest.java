package com.test.rafael.thelibrary.Controller.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;

public record BookRequest(
                          @NotBlank(message = "Name is required")
                          @Size(max = 100, message = "Name must be at most 100 characters")
                          String name,
                          @Size(max = 200, message = "Synopsis must be at most 200 characters")
                          String synopsis,
                          @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
                          @PastOrPresent(message = "Release date cannot be in the future")
                          LocalDate releaseDate,
                          @DecimalMin(value = "0.0", message = "Rating must be between 0 and 5")
                          @DecimalMax(value = "5.0", message = "Rating must be between 0 and 5")
                          double rating,
                          List<Long> literaryGenre
) {
}
