package com.example.pokedexapi.adapters.inbound.rest.dto;

public class PokemonResponseDto {

    private final Long id;
    private final String name;
    private final String type;
    private final String weakness;

    public PokemonResponseDto(Long id, String name, String type, String weakness) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.weakness = weakness;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getWeakness() {
        return weakness;
    }
}