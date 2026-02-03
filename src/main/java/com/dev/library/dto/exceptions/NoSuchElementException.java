package com.dev.library.dto.exceptions;

public class NoSuchElementException extends RuntimeException{

    public NoSuchElementException(Object id){
        super("Error. Element not found");
    }
}
