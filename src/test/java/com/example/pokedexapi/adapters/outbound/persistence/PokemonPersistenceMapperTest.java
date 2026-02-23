package com.example.pokedexapi.adapters.outbound.persistence;

import com.example.pokedexapi.domain.model.Pokemon;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PokemonPersistenceMapperTest {

    private final PokemonPersistenceMapper mapper = new PokemonPersistenceMapper();

    @Test
    void toEntity_should_map_domain_to_entity() {
        // Usamos el constructor rico que creamos en nuestro dominio
        Pokemon domain = new Pokemon(1L, "Pikachu", "Electric", "Ground");

        PokemonEntity entity = mapper.toEntity(domain);

        assertThat(entity).isNotNull();
        assertThat(entity.getId()).isEqualTo(1L);
        assertThat(entity.getName()).isEqualTo("Pikachu");
        assertThat(entity.getType()).isEqualTo("Electric");
        assertThat(entity.getWeakness()).isEqualTo("Ground");
    }

    @Test
    void toDomain_should_map_entity_to_domain() {
        // La entidad usa setters porque es un simple reflejo de la tabla de la base de datos
        PokemonEntity entity = new PokemonEntity();
        entity.setId(2L);
        entity.setName("Charmander");
        entity.setType("Fire");
        entity.setWeakness("Water");

        Pokemon domain = mapper.toDomain(entity);

        assertThat(domain).isNotNull();
        assertThat(domain.getId()).isEqualTo(2L);
        assertThat(domain.getName()).isEqualTo("Charmander");
        assertThat(domain.getType()).isEqualTo("Fire");
        assertThat(domain.getWeakness()).isEqualTo("Water");
    }

    @Test
    void toEntity_should_return_null_when_domain_is_null() {
        PokemonEntity entity = mapper.toEntity(null);

        assertThat(entity).isNull();
    }

    @Test
    void toDomain_should_return_null_when_entity_is_null() {
        Pokemon domain = mapper.toDomain(null);

        assertThat(domain).isNull();
    }
}