package com.example.studymate.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(
            IllegalArgumentException e,
            HttpServletRequest req) {
        return ResponseEntity.badRequest().body(Map.of(
                "error", e.getMessage(),
                "URL", req.getRequestURI()

        ));

    }
}
