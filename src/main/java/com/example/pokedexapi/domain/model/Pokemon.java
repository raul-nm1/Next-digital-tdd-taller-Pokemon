package com.example.pokedexapi.domain.model;

import java.util.Objects;

/**
 * Entidad de Dominio: Representa un Pokémon en el sistema.
 * * Cumple con las reglas del PDF (Pág. 40):
 * - Sin anotaciones JPA
 * - Sin JSON
 * - Sin Spring
 * - Reutilizable, portable, independiente
 */
public class Pokemon {

    // Podríamos usar un ID interno si el negocio lo requiere,
    // pero según los tests, el nombre parece ser el identificador principal.
    private Long id;
    private String name;
    private String type;
    private String weakness;

    // Constructor vacío necesario a veces para ciertas inicializaciones,
    // pero en dominio puro preferimos constructores ricos.
    public Pokemon() {
    }

    public Pokemon(String name, String type, String weakness) {
        validateName(name);
        validateTypeAndWeakness(type, weakness);

        this.name = name;
        this.type = type;
        this.weakness = weakness;
    }

    public Pokemon(Long id, String name, String type, String weakness) {
        this(name, type, weakness);
        this.id = id;
    }

    // --- Reglas de Negocio (Lógica de Dominio) ---
    // El dominio debe protegerse a sí mismo de estados inválidos.
    // Esto previene el escenario "Register a Pokémon with missing data" del feature file.

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del Pokémon no puede estar vacío");
        }
    }

    private void validateTypeAndWeakness(String type, String weakness) {
        if (type == null || type.trim().isEmpty() || weakness == null || weakness.trim().isEmpty()) {
            throw new IllegalArgumentException("Un Pokémon debe tener un tipo y una debilidad registrados");
        }
    }

    // --- Getters ---
    // (En dominio puro evitamos los Setters públicos si queremos inmutabilidad,
    // pero si el Pokémon puede evolucionar o cambiar, podríamos añadirlos con validación).

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    // --- Métodos de comportamiento de negocio (Ejemplo futuro) ---
    // public boolean isSuperEffectiveAgainst(Pokemon otherPokemon) { ... }

    // Equals y HashCode basados en la identidad del negocio (el nombre)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pokemon pokemon = (Pokemon) o;
        return name.equalsIgnoreCase(pokemon.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }
}