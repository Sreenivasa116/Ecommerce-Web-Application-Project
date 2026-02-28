package com.application.exception;

public class ProductCreationFailedException extends RuntimeException{
    public ProductCreationFailedException(String message){
        super(message);
    }
}
