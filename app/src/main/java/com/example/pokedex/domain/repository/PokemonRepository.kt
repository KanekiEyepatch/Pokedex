package com.example.pokedex.domain.repository

import com.example.pokedex.domain.model.Pokemon

interface PokemonRepository {
    suspend fun getPokemonList(limit: Int = 151): List<Pokemon>
    suspend fun getPokemonDetail(name: String): Pokemon
}

