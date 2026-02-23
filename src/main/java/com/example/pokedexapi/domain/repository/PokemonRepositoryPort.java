package com.example.pokedexapi.domain.repository;

import com.example.pokedexapi.domain.model.Pokemon;

import java.util.List;
import java.util.Optional;

public interface PokemonRepositoryPort {

    // Lista completa
    List<Pokemon> findAll();

    // Búsqueda por nombre (El equivalente al findById en Orders)
    Optional<Pokemon> findByName(String name);

    // Búsqueda por tipo (Para el filtro ?type=...)
    List<Pokemon> findByType(String type);

    // Guardar Pokémon
    Pokemon save(Pokemon pokemon);

    // Borrar Pokémon (si lo necesitáramos)
    void delete(Pokemon pokemon);
}