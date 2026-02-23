package com.example.pokedexapi.adapters.outbound.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface JpaPokemonRepository extends JpaRepository<PokemonEntity, Long> {

    // SELECT * FROM pokemon WHERE name = ?
    Optional<PokemonEntity> findByName(String name);

    // SELECT * FROM pokemon WHERE type = ?
    List<PokemonEntity> findByType(String type);
}