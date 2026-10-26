package com.test.rafael.thelibrary.Exception;

public class BookInUseException extends RuntimeException{
    public BookInUseException(String message) {
        super(message);
    }
}
