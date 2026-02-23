package com.example.pokedexapi.adapters.inbound.rest;

import com.example.pokedexapi.domain.exception.PokemonNotFoundException;
import com.example.pokedexapi.domain.exception.PokemonAlreadyExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(PokemonNotFoundException.class)
    public ResponseEntity<Map<String, String>> handlePokemonNotFound(PokemonNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(createErrorBody(ex.getMessage()));
    }

    @ExceptionHandler(PokemonAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> handlePokemonAlreadyExists(PokemonAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(createErrorBody(ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(createErrorBody(ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleOtherExceptions(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(createErrorBody("Error interno en el servidor"));
    }

    // Méto_do auxiliar para crear siempre un JSON con el formato {"error": "mensaje"}
    private Map<String, String> createErrorBody(String message) {
        Map<String, String> body = new HashMap<>();
        body.put("error", message);
        return body;
    }
}