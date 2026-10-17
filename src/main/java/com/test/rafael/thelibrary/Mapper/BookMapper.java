package com.test.rafael.thelibrary.Mapper;

import com.test.rafael.thelibrary.Controller.Request.BookRequest;
import com.test.rafael.thelibrary.Controller.Response.BookResponse;
import com.test.rafael.thelibrary.Controller.Response.LiteraryGenreResponse;
import com.test.rafael.thelibrary.Entity.Book;
import com.test.rafael.thelibrary.Entity.LiteraryGenre;
import lombok.experimental.UtilityClass;

import java.util.List;

@UtilityClass
public class BookMapper {

    public static Book toBook(BookRequest bookRequest){
        List<LiteraryGenre>literaryGenres=bookRequest.literaryGenre()
                .stream()
                .map(literaryGenreId-> LiteraryGenre.builder().id(literaryGenreId).build())
                .toList();

        return Book.builder()
                .name(bookRequest.name())
                .rating(bookRequest.rating())
                .releaseDate(bookRequest.releaseDate())
                .synopsis(bookRequest.synopsis())
                .literaryGenre(literaryGenres)
                .build();
    }
    public static BookResponse toBookResponse(Book book){
        List<LiteraryGenreResponse> literaryGenres = book.getLiteraryGenre()
                .stream()
                .map(literaryGenre -> LiteraryGenreMapper.toLiteraryGenreResponse(literaryGenre))
                .toList();
        return BookResponse.builder()
                .id(book.getId())
                .name(book.getName())
                .rating(book.getRating())
                .synopsis(book.getSynopsis())
                .releaseDate(book.getReleaseDate())
                .literaryGenres(literaryGenres)
                .build();
    }
}
