package com.example.pokedex.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PokemonDetailDto(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val sprites: SpritesDto,
    val types: List<TypeSlotDto>,
    val abilities: List<AbilitySlotDto>,
    val stats: List<StatSlotDto>
)

@Serializable
data class SpritesDto(
    val front_default: String? = null
)

@Serializable
data class TypeSlotDto(
    val type: TypeNameDto
)

@Serializable
data class TypeNameDto(
    val name: String
)

@Serializable
data class AbilitySlotDto(
    val ability: AbilityNameDto
)

@Serializable
data class AbilityNameDto(
    val name: String
)

@Serializable
data class StatSlotDto(
    val base_stat: Int,
    val stat: StatNameDto
)

@Serializable
data class StatNameDto(
    val name: String
)
