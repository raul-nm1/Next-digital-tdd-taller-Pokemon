Feature: Pokédex Management System
  In order to maintain a reliable database of Pokémon
  As a Pokémon Trainer (API user)
  I want to register new Pokémon, retrieve their data, and search for their weaknesses

  # --- REGISTRO DE POKÉMON ---

 Scenario: Register a new Pokémon successfully
   Given a new Pokémon with name "Pikachu", type "Electric", and weakness "Ground"
   When the Pokémon is registered in the system
   Then the Pokémon is saved successfully
   And the response status should be 201

  Scenario: Register a Pokémon that already exists
    Given an existing Pokémon with name "Charmander", type "Fire", and weakness "Water"
    When I try to register a Pokémon with name "Charmander", type "Fire", and weakness "Water"
    Then the system should reject the registration
    And the response status should be 409

  Scenario: Register a Pokémon with missing data (invalid payload)
    When I try to register a Pokémon with name "Bulbasaur" but missing type and weakness
    Then the system should reject the registration
    And the response status should be 400

  # --- BÚSQUEDA Y RECUPERACIÓN DE DATOS ---

  Scenario: Retrieve an existing Pokémon by its name
    Given an existing Pokémon with name "Squirtle", type "Water", and weakness "Electric"
    When I search for the Pokémon named "Squirtle"
    Then I should receive the Pokémon data containing type "Water" and weakness "Electric"
    And the response status should be 200

  Scenario: Search for a Pokémon that does not exist
    When I search for the Pokémon named "Mewtwo"
    Then the system should indicate that the Pokémon is not found
    And the response status should be 404

  Scenario: Retrieve a list of all registered Pokémon
    Given an existing Pokémon with name "Pidgey", type "Normal", and weakness "Electric"
    And an existing Pokémon with name "Rattata", type "Normal", and weakness "Fighting"
    When I request the list of all Pokémon
    Then the response should contain at least 2 Pokémon
    And the response status should be 200

  # --- BÚSQUEDAS ESPECÍFICAS (Opcional pero recomendado para este dominio) ---

  Scenario: Search Pokémon by type
    Given an existing Pokémon with name "Geodude", type "Rock", and weakness "Water"
    And an existing Pokémon with name "Onix", type "Rock", and weakness "Grass"
    When I search for all Pokémon of type "Rock"
    Then the response should contain "Geodude" and "Onix"
    And the response status should be 200