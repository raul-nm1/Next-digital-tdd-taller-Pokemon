package com.example.pokedexapi.adapters.outbound.persistence;

import com.example.pokedexapi.domain.model.Pokemon;
import com.example.pokedexapi.domain.repository.PokemonRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PokemonRepositoryAdapter implements PokemonRepositoryPort {

    private final JpaPokemonRepository jpaRepository;
    private final PokemonPersistenceMapper mapper;

    public PokemonRepositoryAdapter(JpaPokemonRepository jpaRepository, PokemonPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Pokemon> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Pokemon> findByName(String name) {
        return jpaRepository.findByName(name)
                .map(mapper::toDomain);
    }

    @Override
    public List<Pokemon> findByType(String type) {
        return jpaRepository.findByType(type)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Pokemon save(Pokemon pokemon) {
        PokemonEntity entity = mapper.toEntity(pokemon);
        PokemonEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public void delete(Pokemon pokemon) {
        PokemonEntity entity = mapper.toEntity(pokemon);
        jpaRepository.delete(entity);
    }
}