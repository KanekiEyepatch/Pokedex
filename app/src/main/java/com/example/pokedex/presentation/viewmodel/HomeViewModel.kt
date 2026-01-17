package com.example.pokedex.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.data.remote.api.PokemonApi
import com.example.pokedex.data.repository.PokemonRepositoryImpl
import com.example.pokedex.domain.model.Pokemon
import com.example.pokedex.domain.usecase.GetPokemonListUseCase
import com.example.pokedex.domain.usecase.SearchPokemonUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val repository = PokemonRepositoryImpl(PokemonApi())
    private val getPokemonListUseCase = GetPokemonListUseCase(repository)
    private val searchPokemonUseCase = SearchPokemonUseCase()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _pokemons = MutableStateFlow<List<Pokemon>>(emptyList())
    private val _filteredList = MutableStateFlow<List<Pokemon>>(emptyList())

    val pokemons: StateFlow<List<Pokemon>> = _pokemons
    val filteredList: StateFlow<List<Pokemon>> = _filteredList

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    fun loadPokemonList() {
        viewModelScope.launch {
            _isLoading.value = true
            val list = getPokemonListUseCase()
            _pokemons.value = list
            _filteredList.value = list
            _isLoading.value = false
        }
    }

    fun onSearch(query: String) {
        _searchQuery.value = query
        _filteredList.value = searchPokemonUseCase(_pokemons.value, query)
    }
}
