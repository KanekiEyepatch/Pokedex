package com.example.pokedex.domain.model

data class Pokemon(
    val id: Int = 0,
    val name: String,
    val imageUrl: String = "",
    val height: Int = 0,
    val weight: Int = 0,
    val types: List<String> = emptyList(),
    val abilities: List<String> = emptyList(),
    val stats: List<Stat> = emptyList()
)


data class Stat(
    val name: String,
    val value: Int
)