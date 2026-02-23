package com.example.pokedexapi.adapters.inbound.rest;

import com.example.pokedexapi.adapters.inbound.rest.dto.PokemonRequestDto;
import com.example.pokedexapi.adapters.inbound.rest.dto.PokemonResponseDto;
import com.example.pokedexapi.domain.model.Pokemon;

public class PokemonRestMapper {

    public Pokemon toDomain(PokemonRequestDto dto) {
        // Si falta el 'type' o el 'weakness', lanzará un IllegalArgumentException automáticamente
        return new Pokemon(
                dto.getName(),
                dto.getType(),
                dto.getWeakness()
        );
    }

    public PokemonResponseDto toResponse(Pokemon pokemon) {
        return new PokemonResponseDto(
                pokemon.getId(),
                pokemon.getName(),
                pokemon.getType(),
                pokemon.getWeakness()
        );
    }
}