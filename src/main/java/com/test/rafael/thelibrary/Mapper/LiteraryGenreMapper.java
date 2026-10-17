package com.test.rafael.thelibrary.Mapper;

import com.test.rafael.thelibrary.Controller.Request.LiteraryGenreRequest;
import com.test.rafael.thelibrary.Controller.Response.LiteraryGenreResponse;
import com.test.rafael.thelibrary.Entity.LiteraryGenre;
import lombok.experimental.UtilityClass;

@UtilityClass
public class LiteraryGenreMapper {
    public static LiteraryGenre toLiteraryGenre(LiteraryGenreRequest literaryGenreRequest){
        return LiteraryGenre.builder()
                .name(literaryGenreRequest.name())
                .build();
    }
    public static LiteraryGenreResponse toLiteraryGenreResponse(LiteraryGenre literaryGenre){
        return LiteraryGenreResponse.builder()
                .id(literaryGenre.getId())
                .name(literaryGenre.getName())
                .build();

    }
}
