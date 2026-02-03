package com.dev.library.dto.handler;

import com.dev.library.dto.exceptions.NoSuchElementException;
import com.dev.library.dto.standard.StandardError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class NoSuchFileHandler {

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<StandardError> noSuchFileException(NoSuchElementException e, HttpServletRequest request){
        String error = "Element not found";
        HttpStatus status = HttpStatus.NOT_FOUND;
        StandardError standardError = new StandardError(Instant.now(), status.value(), error, "Element not found", request.getRequestURI());
        return ResponseEntity.status(status).body(standardError);
    }
}
