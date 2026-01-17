package com.example.pokedex.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PokemonListDto(
    val results: List<PokemonListItemDto>
)

@Serializable
data class PokemonListItemDto(
    val name: String,
    val url: String
)
