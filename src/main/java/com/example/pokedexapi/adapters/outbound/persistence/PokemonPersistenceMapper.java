package com.example.pokedexapi.adapters.outbound.persistence;

import com.example.pokedexapi.domain.model.Pokemon;
import org.springframework.stereotype.Component;

@Component
public class PokemonPersistenceMapper {

    public PokemonEntity toEntity(Pokemon domain) {
        if (domain == null) {
            return null;
        }

        PokemonEntity entity = new PokemonEntity();
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setType(domain.getType());
        entity.setWeakness(domain.getWeakness());
        return entity;
    }

    public Pokemon toDomain(PokemonEntity entity) {
        if (entity == null) {
            return null;
        }

        // Usamos el constructor enriquecido del dominio
        return new Pokemon(
                entity.getId(),
                entity.getName(),
                entity.getType(),
                entity.getWeakness()
        );
    }
}