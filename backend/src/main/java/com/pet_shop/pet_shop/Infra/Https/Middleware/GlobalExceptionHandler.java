package com.pet_shop.pet_shop.Infra.Https.Middleware;

import java.util.Map;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<?> clienteDuplicate(DuplicateKeyException exception) {
        return ResponseEntity.badRequest().body(
                Map.of("error", "Não foi possível cadastrar o cliente. Um registro com esses dados já existe."));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handler(Exception exception) {
        return ResponseEntity.badRequest().body(Map.of("error", exception.getMessage()));
    }
}
