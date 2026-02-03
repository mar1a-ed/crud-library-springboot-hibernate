package com.dev.library.dto.exceptions;

public class DataIntegrityViolationException extends RuntimeException {
    public DataIntegrityViolationException(Object id) {
        super("Error. Data Integrity(Foreign Key)");
    }
}
