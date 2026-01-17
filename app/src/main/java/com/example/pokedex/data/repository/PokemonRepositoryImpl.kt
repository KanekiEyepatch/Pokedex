package com.example.pokedex.data.repository

import com.example.pokedex.domain.model.Pokemon
import com.example.pokedex.domain.repository.PokemonRepository
import com.example.pokedex.data.remote.api.PokemonApi
import com.example.pokedex.domain.model.Stat

class PokemonRepositoryImpl(
    private val api: PokemonApi
) : PokemonRepository {

    override suspend fun getPokemonList(limit: Int): List<Pokemon> {
        val response = api.getPokemonList(limit)

        return response.results.map { item ->
            val id = item.url
                .trimEnd('/')
                .substringAfterLast("/")
                .toInt()

            val imageUrl =
                "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png"

            Pokemon(
                id = id,
                name = item.name,
                imageUrl = imageUrl
            )
        }
    }


    override suspend fun getPokemonDetail(name: String): Pokemon {
        val detail = api.getPokemonDetail(name)

        return Pokemon(
            id = detail.id,
            name = detail.name,
            imageUrl = detail.sprites.front_default ?: "",
            height = detail.height,
            weight = detail.weight,
            types = detail.types.map { it.type.name },
            abilities = detail.abilities.map { it.ability.name },
            stats = detail.stats.map {
                Stat(
                    name = it.stat.name,
                    value = it.base_stat
                )
            }
        )
    }
}