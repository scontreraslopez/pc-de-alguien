package net.iessochoa.sergiocontreras.pcdealguien.data

import net.iessochoa.sergiocontreras.pcdealguien.model.Generation
import net.iessochoa.sergiocontreras.pcdealguien.model.Pokemon
import net.iessochoa.sergiocontreras.pcdealguien.network.RetrofitClient
import kotlin.text.toInt

/*
 * El repositorio es el único que conoce de dónde vienen los datos (aquí, la red) y el que
 * traduce DTO -> modelo de dominio. El ViewModel solo le pide Generation y Pokemon y no sabe
 * nada de Retrofit, de JSON ni de DTOs.
 *
 *   PokeApiService --(GenerationListResponse, GenerationResponse: DTOs)--> PokemonRepository
 *   PokemonRepository --(Generation, Pokemon: dominio)--> PokemonViewModel --> UI
 */
class PokemonRepository {

    // TODO 5a: Traer la lista de generaciones para el selector
    //  1. val response = RetrofitClient.service.getGenerations()
    //  2. Convertir cada elemento de "results" con el mapper toGeneration() (TODO 4)
    //  3. Devolver la List<Generation>
    //  Los errores (sin red, 404...) NO se capturan aquí: se dejan subir para que los trate el
    //  ViewModel con su try/catch.
    suspend fun getGenerations(): List<Generation> =
        RetrofitClient.service.getGenerations().results.map { generation ->
            val generationSplit = generation.url.split('/')
            Generation(
                id = generationSplit[generationSplit.size -2].toInt(),
                name = generation.name
            )
        }
    //DONE("TODO 5a: llamar a RetrofitClient.service y mapear a Generation")

    // TODO 5b: Traer los pokemon de una generación
    //  1. val response = RetrofitClient.service.getGeneration(generationId)
    //  2. Convertir cada elemento de "pokemon_species" con el mapper toPokemon() (TODO 4)
    //  3. Devolver la List<Pokemon>
    suspend fun getPokemonByGeneration(generationId: Int): List<Pokemon> =
        RetrofitClient.service.getGeneration(generationId).pokemonSpecies.map { pokemonSpecie ->
            val pokemonSplit = pokemonSpecie.url.split('/')
            val pokemonId = pokemonSplit[pokemonSplit.size -2].toInt()
            Pokemon(
                name = pokemonSpecie.name,
                imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$pokemonId.png"
            )
        }
        
        // TODO("TODO 5b: llamar a RetrofitClient.service y mapear a Pokemon")
}
