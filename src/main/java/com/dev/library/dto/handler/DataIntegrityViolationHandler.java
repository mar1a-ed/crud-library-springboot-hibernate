package com.dev.library.dto.handler;

import com.dev.library.dto.exceptions.DataIntegrityViolationException;
import com.dev.library.dto.standard.StandardError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class DataIntegrityViolationHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<StandardError> dataIntegrityViolation(DataIntegrityViolationException e, HttpServletRequest request){
        String error = "Foreign Key";
        HttpStatus status = HttpStatus.CONFLICT;
        StandardError standardError = new StandardError(Instant.now(), status.value(), error, "Data Integrity", request.getRequestURI());
        return ResponseEntity.status(status).body(standardError);
    }

}
