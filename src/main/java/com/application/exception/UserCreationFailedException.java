package com.application.exception;

public class UserCreationFailedException extends RuntimeException{
    public UserCreationFailedException(String message){
        super(message);
    }
}
