package com.example.pokedex.presentation.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.pokedex.domain.model.Pokemon

@Composable
fun PokemonDetailContent(pokemon: Pokemon) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Image(
            painter = rememberAsyncImagePainter(pokemon.imageUrl),
            contentDescription = pokemon.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("ID: ${pokemon.id}", style = MaterialTheme.typography.bodyMedium)
        Text("Height: ${pokemon.height}", style = MaterialTheme.typography.bodyMedium)
        Text("Weight: ${pokemon.weight}", style = MaterialTheme.typography.bodyMedium)

        Spacer(modifier = Modifier.height(16.dp))

        Text("Types:", style = MaterialTheme.typography.titleSmall)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            pokemon.types.forEach {
                Chip(text = it)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Abilities:", style = MaterialTheme.typography.titleSmall)
        Column {
            pokemon.abilities.forEach {
                Text("- $it", style = MaterialTheme.typography.bodyMedium)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Stats:", style = MaterialTheme.typography.titleSmall)
        Column {
            pokemon.stats.forEach {
                Text("${it.name}: ${it.value}", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
