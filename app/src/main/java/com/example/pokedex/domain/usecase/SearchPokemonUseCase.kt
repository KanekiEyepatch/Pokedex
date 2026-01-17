package com.example.pokedex.domain.usecase

import com.example.pokedex.domain.model.Pokemon

class SearchPokemonUseCase {
    operator fun invoke(list: List<Pokemon>, query: String): List<Pokemon> {
        if (query.isBlank()) return list
        return list.filter {
            it.name.contains(query.trim(), ignoreCase = true)
        }
    }
}
