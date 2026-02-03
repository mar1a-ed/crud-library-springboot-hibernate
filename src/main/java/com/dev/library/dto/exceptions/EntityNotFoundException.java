package com.dev.library.dto.exceptions;

public class EntityNotFoundException extends RuntimeException{

    public EntityNotFoundException(Object id){
        super("Error. Entity not found");
    }
}
