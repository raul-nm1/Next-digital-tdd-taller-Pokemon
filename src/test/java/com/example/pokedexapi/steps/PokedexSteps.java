package com.example.pokedexapi.steps;

import com.example.pokedexapi.adapters.outbound.persistence.JpaPokemonRepository;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class PokedexSteps {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private JpaPokemonRepository repository;


    @Before
    public void setupDatabase() {
        repository.deleteAll(); // limpiar los pokemon
    }

    private Map<String, Object> pokemonRequest;
    private String searchName;
    private ResponseEntity<?> response;

    @Given("a new Pokémon with name {string}, type {string}, and weakness {string}")
    public void givenNewPokemon(String name, String type, String weakness) {
        pokemonRequest = new HashMap<>();
        pokemonRequest.put("name", name);
        pokemonRequest.put("type", type);
        pokemonRequest.put("weakness", weakness);
    }

    @Given("an existing Pokémon with name {string}, type {string}, and weakness {string}")
    public void givenExistingPokemon(String name, String type, String weakness) {
        Map<String, Object> request = new HashMap<>();
        request.put("name", name);
        request.put("type", type);
        request.put("weakness", weakness);

        // Guardamos el Pokémon en el sistema antes de que empiece la prueba
        ResponseEntity<Map> createResponse =
                restTemplate.postForEntity("/pokemon", request, Map.class);

        // Verificamos que la preparación del test no falló
        assertThat(createResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
    }

    // ---------- WHEN ----------

    @When("the Pokémon is registered in the system")
    public void whenPokemonIsRegistered() {
        // Simulamos la llamada POST /pokemon
        response = restTemplate.postForEntity("/pokemon", pokemonRequest, Map.class);
    }

    @When("I try to register a Pokémon with name {string}, type {string}, and weakness {string}")
    public void whenTryToRegisterPokemon(String name, String type, String weakness) {
        Map<String, Object> request = new HashMap<>();
        request.put("name", name);
        request.put("type", type);
        request.put("weakness", weakness);

        response = restTemplate.postForEntity("/pokemon", request, Map.class);
    }

    @When("I try to register a Pokémon with name {string} but missing type and weakness")
    public void whenTryToRegisterInvalidPokemon(String name) {
        Map<String, Object> request = new HashMap<>();
        request.put("name", name);
        // Faltan campos intencionadamente (Payload inválido)

        response = restTemplate.postForEntity("/pokemon", request, Map.class);
    }

    @When("I search for the Pokémon named {string}")
    public void whenSearchPokemonByName(String name) {
        this.searchName = name;
        // Simulamos la llamada GET /pokemon/{name}
        response = restTemplate.getForEntity("/pokemon/" + name, Map.class);
    }

    @When("I request the list of all Pokémon")
    public void whenRequestAllPokemon() {
        // Simulamos la llamada GET /pokemon
        response = restTemplate.getForEntity("/pokemon", List.class);
    }

    @When("I search for all Pokémon of type {string}")
    public void whenSearchPokemonByType(String type) {
        // Simulamos la llamada GET /pokemon?type={type}
        response = restTemplate.getForEntity("/pokemon?type=" + type, List.class);
    }

    // ---------- THEN ----------

    @Then("the Pokémon is saved successfully")
    public void thenPokemonIsSavedSuccessfully() {
        // Verificamos que el código devuelto es un 2xx (ej. 201 Created)
        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();

        // Verificamos que el cuerpo no es nulo y tiene un ID o el nombre correcto
        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertThat(body).isNotNull();
        assertThat(body.get("name")).isEqualTo(pokemonRequest.get("name"));
    }

    @Then("the system should reject the registration")
    public void thenSystemRejectsRegistration() {
        // Verificamos que el código devuelto es un error (4xx)
        assertThat(response.getStatusCode().is4xxClientError()).isTrue();
    }

    @Then("I should receive the Pokémon data containing type {string} and weakness {string}")
    public void thenReceivePokemonData(String expectedType, String expectedWeakness) {
        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertThat(body).isNotNull();
        assertThat(body.get("name")).isEqualTo(searchName);
        assertThat(body.get("type")).isEqualTo(expectedType);
        assertThat(body.get("weakness")).isEqualTo(expectedWeakness);
    }

    @Then("the system should indicate that the Pokémon is not found")
    public void thenSystemIndicatesNotFound() {
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Then("the response should contain at least {int} Pokémon")
    public void thenResponseContainsAtLeastPokemon(int minimumCount) {
        List<?> body = (List<?>) response.getBody();
        assertThat(body).isNotNull();
        assertThat(body.size()).isGreaterThanOrEqualTo(minimumCount);
    }

    @Then("the response should contain {string} and {string}")
    public void thenResponseContainsSpecificPokemon(String expectedPokemon1, String expectedPokemon2) {
        List<Map<String, Object>> body = (List<Map<String, Object>>) response.getBody();
        assertThat(body).isNotNull();

        // Extraemos solo los nombres de la lista de Pokémon de vuelta
        List<String> names = body.stream()
                .map(pokemon -> (String) pokemon.get("name"))
                .toList();

        assertThat(names).contains(expectedPokemon1, expectedPokemon2);
    }

    @Then("the response status should be {int}")
    public void thenResponseStatusShouldBe(Integer expectedStatus) {
        assertThat(response.getStatusCode().value()).isEqualTo(expectedStatus);
    }
}