package com.example.pokedex.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.data.remote.api.PokemonApi
import com.example.pokedex.domain.model.Pokemon
import com.example.pokedex.domain.repository.PokemonRepository
import com.example.pokedex.data.repository.PokemonRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val repository: PokemonRepository = PokemonRepositoryImpl(PokemonApi())
) : ViewModel() {

    private val _pokemon = MutableStateFlow<Pokemon?>(null)
    val pokemon: StateFlow<Pokemon?> = _pokemon

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private var currentId: Int = 1

    fun load(name: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = repository.getPokemonDetail(name)
            currentId = result.id
            _pokemon.value = result
            _isLoading.value = false
        }
    }

    fun nextPokemon() {
        viewModelScope.launch {
            _isLoading.value = true
            currentId += 1
            _pokemon.value = repository.getPokemonDetail(currentId.toString())
            _isLoading.value = false
        }
    }

    fun previousPokemon() {
        if (currentId <= 1) return

        viewModelScope.launch {
            _isLoading.value = true
            currentId -= 1
            _pokemon.value = repository.getPokemonDetail(currentId.toString())
            _isLoading.value = false
        }
    }
}
