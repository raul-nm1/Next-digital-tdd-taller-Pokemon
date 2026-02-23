package com.example.pokedexapi.application.service;

import com.example.pokedexapi.application.port.inbound.PokemonUseCase;
import com.example.pokedexapi.domain.exception.PokemonAlreadyExistsException;
import com.example.pokedexapi.domain.exception.PokemonNotFoundException;
import com.example.pokedexapi.domain.model.Pokemon;
import com.example.pokedexapi.domain.repository.PokemonRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PokemonService implements PokemonUseCase {

    // Dependemos del PUERTO de salida, no de una base de datos concreta (Principio DIP)
    private final PokemonRepositoryPort repository;

    public PokemonService(PokemonRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Pokemon registerPokemon(Pokemon pokemon) {
        // Regla de negocio requerida por el test: no permitir duplicados
        if (repository.findByName(pokemon.getName()).isPresent()) {
            throw new PokemonAlreadyExistsException(pokemon.getName());
        }
        return repository.save(pokemon);
    }

    @Override
    public Pokemon getPokemonByName(String name) {
        // Regla de negocio requerida por el test: si no existe, lanzar excepción
        return repository.findByName(name)
                .orElseThrow(() -> new PokemonNotFoundException(name));
    }

    @Override
    public List<Pokemon> getAllPokemon() {
        return repository.findAll();
    }

    @Override
    public List<Pokemon> getPokemonByType(String type) {
        return repository.findByType(type);
    }
}