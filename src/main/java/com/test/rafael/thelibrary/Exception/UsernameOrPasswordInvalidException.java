package com.test.rafael.thelibrary.Exception;

public class UsernameOrPasswordInvalidException extends RuntimeException {
    public UsernameOrPasswordInvalidException(String message){
        super(message);
    }
}
