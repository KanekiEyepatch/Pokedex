package com.example.pokedex.data.remote.api

import com.example.pokedex.data.model.PokemonListResponse
import com.example.pokedex.data.remote.dto.PokemonDetailDto
import com.example.pokedex.data.remote.api.KtorClient.client
import io.ktor.client.call.*
import io.ktor.client.request.*

class PokemonApi {

    private val baseUrl = "https://pokeapi.co/api/v2"

    suspend fun getPokemonList(limit: Int = 151): PokemonListResponse {
        return client.get("$baseUrl/pokemon?limit=$limit").body()
    }

    suspend fun getPokemonDetail(name: String): PokemonDetailDto {
        return client.get("$baseUrl/pokemon/$name").body()
    }
}
