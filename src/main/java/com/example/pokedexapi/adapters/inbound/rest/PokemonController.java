package com.example.pokedexapi.adapters.inbound.rest;

import com.example.pokedexapi.adapters.inbound.rest.dto.PokemonRequestDto;
import com.example.pokedexapi.adapters.inbound.rest.dto.PokemonResponseDto;
import com.example.pokedexapi.application.port.inbound.PokemonUseCase;
import com.example.pokedexapi.domain.model.Pokemon;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {

    // El Controller solo conoce el puerto de entrada
    private final PokemonUseCase useCase;
    private final PokemonRestMapper mapper = new PokemonRestMapper();

    public PokemonController(PokemonUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // Esto satisface el status should be 201 del test
    public PokemonResponseDto register(@RequestBody PokemonRequestDto request) {
        Pokemon pokemon = mapper.toDomain(request);
        Pokemon created = useCase.registerPokemon(pokemon);
        return mapper.toResponse(created);
    }

    @GetMapping("/{name}")
    public PokemonResponseDto getByName(@PathVariable String name) {
        Pokemon pokemon = useCase.getPokemonByName(name);
        return mapper.toResponse(pokemon);
    }

    // Este endpoint maneja tanto el Get all como el Search by type del feature file
    @GetMapping
    public List<PokemonResponseDto> getPokemons(@RequestParam(required = false) String type) {
        List<Pokemon> pokemons;

        if (type != null && !type.isBlank()) {
            pokemons = useCase.getPokemonByType(type);
        } else {
            pokemons = useCase.getAllPokemon();
        }

        return pokemons.stream()
                .map(mapper::toResponse)
                .toList();
    }
}