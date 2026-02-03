package com.dev.library.dto.handler;

import com.dev.library.dto.exceptions.EntityNotFoundException;
import com.dev.library.dto.standard.StandardError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import javax.swing.text.html.parser.Entity;
import java.time.Instant;

@ControllerAdvice
public class EntityNotFoundHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<StandardError> entityNotFoundHandler(EntityNotFoundException e, HttpServletRequest request){
        String error = "Entity not found";
        HttpStatus status = HttpStatus.NOT_FOUND;
        StandardError standardError = new StandardError(Instant.now(), status.value(), error, "Entity not found", request.getRequestURI());
        return ResponseEntity.status(status).body(standardError);
    }
}
