package com.example.pokedexapi.adapters.inbound.rest.dto;

public class PokemonRequestDto {

    private String name;
    private String type;
    private String weakness;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getWeakness() {
        return weakness;
    }

    public void setWeakness(String weakness) {
        this.weakness = weakness;
    }
}