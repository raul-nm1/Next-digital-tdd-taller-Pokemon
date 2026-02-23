package com.example.pokedexapi.domain.exception;

public class PokemonAlreadyExistsException extends RuntimeException {

    public PokemonAlreadyExistsException(String name) {
        super("El Pokémon '" + name + "' ya está registrado en la Pokédex.");
    }
}