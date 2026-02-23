package com.example.pokedexapi.application.port.inbound;

import com.example.pokedexapi.domain.model.Pokemon;
import java.util.List;

/**
 * Puerto de Entrada (Input Port): Contrato de casos de uso del sistema.
 * * Cumple con las reglas del PDF (Pág. 38):
 * - Es una interfaz pura.
 * - Define QUÉ puede hacer el sistema (los casos de uso).
 * - NO dice CÓMO se hace (no hay lógica aquí).
 * - Es lo que el Controller va a llamar, aislando la entrada del negocio real.
 */
public interface PokemonUseCase {

    // Equivalente al escenario: "Register a new Pokémon successfully"
    Pokemon registerPokemon(Pokemon pokemon);

    // Equivalente al escenario: "Retrieve an existing Pokémon by its name"
    Pokemon getPokemonByName(String name);

    // Equivalente al escenario: "Retrieve a list of all registered Pokémon"
    List<Pokemon> getAllPokemon();

    // Equivalente al escenario: "Search Pokémon by type"
    List<Pokemon> getPokemonByType(String type);
}