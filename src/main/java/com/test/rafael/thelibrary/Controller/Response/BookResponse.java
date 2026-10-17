package com.test.rafael.thelibrary.Controller.Response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.test.rafael.thelibrary.Entity.LiteraryGenre;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record BookResponse(
        Long id,
        String name,
        String synopsis,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
        LocalDate releaseDate,
        double rating,
        List<LiteraryGenreResponse>literaryGenres
) {
}
