package net.iessochoa.sergiocontreras.pcdealguien.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import net.iessochoa.sergiocontreras.pcdealguien.data.PokemonRepository

class PokemonViewModel : ViewModel() {
    // El ViewModel pide Generation y Pokemon al repositorio; no conoce Retrofit ni los DTOs.
    private val repository = PokemonRepository()

    // Estado de la pantalla. _uiState es privado: solo el ViewModel lo modifica.
    // La UI observa uiState, que es de solo lectura.
    private val _uiState = MutableStateFlow(PokemonScreenUiState())
    val uiState: StateFlow<PokemonScreenUiState> = _uiState.asStateFlow()

    // Al crearse el ViewModel pedimos ya las generaciones para rellenar el selector
    init {
        fetchGenerations()
    }

    // Trae la lista de generaciones para el selector
    fun fetchGenerations() {
        viewModelScope.launch {
            try {
                val generations = repository.getGenerations()
                _uiState.update { currentState ->
                    currentState.copy(
                        generations = generations
                    )
                }
                // TODO 6a: Pedir las generaciones y actualizar _uiState
                //  1. val generations = repository.getGenerations()
                //  2. Publicar la lista en _uiState (campo generations)

            } catch (e: Exception) {
                // TODO 6a: Publicar el error en _uiState (en lugar de solo imprimirlo)
                e.printStackTrace()
            }
        }
    }

    // Trae los pokemon de la generación elegida
    fun fetchPokemonByGeneration(generationId: Int) {
        viewModelScope.launch {
                val pokemonList = repository.getPokemonByGeneration(generationId)
                _uiState.update { currentState ->
                    currentState.copy(
                        pokemonList = pokemonList
                    )
                }
                // TODO 6b: Pedir los pokemon y actualizar _uiState
                //  1. Indicar que estamos cargando
                //  2. val pokemon = repository.getPokemonByGeneration(generationId)
                //  3. Publicar la lista resultante en _uiState (sin perder las generaciones)

            /*
            } catch (e: Exception) {
                // TODO 6b: Publicar el error en _uiState (en lugar de solo imprimirlo)
                e.printStackTrace()
            }
            */
        }
    }
}
