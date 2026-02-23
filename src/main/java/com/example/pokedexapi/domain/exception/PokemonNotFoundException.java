package com.example.pokedexapi.domain.exception;

public class PokemonNotFoundException extends RuntimeException {

    public PokemonNotFoundException(String name) {
        super("No se encontró ningún Pokémon con el nombre: " + name);
    }

    // Si en el futuro buscas por ID, puedes tener este otro constructor:
    public PokemonNotFoundException(Long id) {
        super("No se encontró ningún Pokémon con el ID: " + id);
    }
}