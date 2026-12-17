package net.iessochoa.sergiocontreras.pcdealguien.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import net.iessochoa.sergiocontreras.pcdealguien.model.Generation
import net.iessochoa.sergiocontreras.pcdealguien.model.Pokemon

/*
 * DTO vs modelo de dominio: dos clases distintas para dos cosas distintas.
 *
 *  - DTO (Data Transfer Object, este fichero): refleja el JSON de la API tal cual viene.
 *    Si PokeApi cambia el JSON, solo se toca esta capa.
 *  - Modelo de dominio (model/Pokemon.kt, model/Generation.kt): lo que realmente necesita la
 *    app. La UI solo usa estos.
 *
 * Los separamos para que la UI no dependa del formato de la API. El puente entre los dos son
 * los mappers (toGeneration y toPokemon, más abajo) y quien los llama es el repositorio
 * (data/PokemonRepository.kt).
 */

// TODO 1: Crear las Data Classes según el JSON de las dos llamadas que vamos a hacer:
//
//  A) https://pokeapi.co/api/v2/generation/   -> la lista de generaciones (para el selector)
//     { "results": [ { "name": "generation-i", "url": "https://pokeapi.co/api/v2/generation/1/" }, ... ] }
//
//  B) https://pokeapi.co/api/v2/generation/{id}/   -> los pokemon de una generación
//     { "pokemon_species": [ { "name": "bulbasaur", "url": "https://pokeapi.co/api/v2/pokemon-species/1/" }, ... ] }
//
//  - Anótalas con @Serializable (kotlinx.serialization).
//  - Si el nombre del JSON no es cómodo en Kotlin ("pokemon_species"), usa @SerialName("pokemon_species").
//  - Son DTOs: reflejan el JSON tal cual y solo viven en la capa network.

// Respuesta de la llamada A
@Serializable
data class GenerationListResponse(
    // DONE: Mapear el array "results" (una lista de GenerationSummary)
    val count: Int,
    val results: List<GenerationSummary>
)

// Cada elemento de "results"
@Serializable
data class GenerationSummary(
    // DONE: Necesitamos el nombre y la url para luego sacar el ID
    val name: String,
    val url: String
)

@Serializable
// Respuesta de la llamada B
data class GenerationResponse(
    // DONE: Mapear el array "pokemon_species" (una lista de PokemonSpecies)
    val id: Int,
    @SerialName("pokemon_species") val pokemonSpecies: List<PokemonSpecie>
)

@Serializable
// Cada elemento de "pokemon_species"
data class PokemonSpecie(
    // DONE: Necesitamos el nombre y la url para luego sacar el ID
    val name: String,
    val url: String
)

// TODO 4: Convertir los DTOs en modelos de dominio (model/)
//  1. Tanto GenerationSummary como PokemonSpecies traen el id dentro de la url:
//     "https://pokeapi.co/api/v2/generation/4/" -> 4   |   ".../pokemon-species/25/" -> 25
//     Añade a cada una una propiedad calculada `id` que lo extraiga.
//     Pista: trimEnd('/'), substringAfterLast('/') y toInt().
//     (La lógica es la misma en las dos: piensa cómo no repetirla.)
//  2. GenerationSummary.toGeneration(): Generation(id, name)
//  3. PokemonSpecies.toPokemon(): Pokemon(name, imageUrl), con
//     imageUrl = https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/{id}.png
fun GenerationSummary.toGeneration(): Generation =
    TODO("TODO 4: devolver Generation(id, name)")

fun PokemonSpecie.toPokemon(): Pokemon =
    TODO("TODO 4: devolver Pokemon(name, imageUrl)")
