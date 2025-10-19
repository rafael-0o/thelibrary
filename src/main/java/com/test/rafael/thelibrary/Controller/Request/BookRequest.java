package com.test.rafael.thelibrary.Controller.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.test.rafael.thelibrary.Entity.LiteraryGenre;

import java.time.LocalDate;
import java.util.List;

public record BookRequest(
                          String name,
                          String synopsis,
                          @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
                          LocalDate releaseDate,
                          double rating,
                          List<Long> literaryGenre
) {
}
