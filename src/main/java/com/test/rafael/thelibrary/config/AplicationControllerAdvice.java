package com.test.rafael.thelibrary.config;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.test.rafael.thelibrary.Exception.UsernameOrPasswordInvalidException;
;

@RestControllerAdvice
public class AplicationControllerAdvice {
    public String handlerNotFoundException(UsernameOrPasswordInvalidException ex){
        return ex.getMessage();
    }
}
