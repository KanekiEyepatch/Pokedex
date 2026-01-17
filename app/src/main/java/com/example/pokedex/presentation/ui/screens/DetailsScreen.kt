package com.example.pokedex.presentation.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.*
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.pokedex.presentation.ui.components.Chip
import com.example.pokedex.presentation.ui.components.InfoCard
import com.example.pokedex.presentation.viewmodel.DetailsViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import com.example.pokedex.presentation.ui.components.NavigationButtons

@Composable
fun DetailsScreen(
    name: String,
    navController: NavController,
    viewModel: DetailsViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val pokemon by viewModel.pokemon.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.load(name)
    }

    // KEYBOARD HANDLING
    val keyModifier = Modifier.onKeyEvent { event ->
        if (event.type == KeyEventType.KeyDown) {
            when (event.key) {
                Key.DirectionLeft -> {
                    viewModel.previousPokemon()
                    true
                }
                Key.DirectionRight -> {
                    viewModel.nextPokemon()
                    true
                }
                Key.Backspace, Key.Escape -> {
                    navController.popBackStack()
                    true
                }
                else -> false
            }
        } else false
    }

    if (isLoading) {
        Box(modifier = Modifier.fillMaxSize()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
        return
    }

    pokemon?.let { p ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
                .then(keyModifier)
        ) {

            // BACK BUTTON
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }

            Spacer(modifier = Modifier.height(8.dp))

            NavigationButtons(
                onPrevious = { viewModel.previousPokemon() },
                onNext = { viewModel.nextPokemon() }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // IMAGE + NAME
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = p.imageUrl,
                    contentDescription = p.name,
                    modifier = Modifier.size(220.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = p.name.uppercase(),
                    style = MaterialTheme.typography.titleLarge
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // INFO CARDS
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                InfoCard(title = "ID", value = p.id.toString())
                Spacer(modifier = Modifier.width(12.dp))
                InfoCard(title = "Height", value = p.height.toString())
                Spacer(modifier = Modifier.width(12.dp))
                InfoCard(title = "Weight", value = p.weight.toString())
            }

            Spacer(modifier = Modifier.height(20.dp))

            // TYPES
            Text(text = "Types", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(p.types) { type ->
                    Chip(text = type)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ABILITIES
            Text(text = "Abilities", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                p.abilities.forEach { ability ->
                    Text(text = "• $ability", style = MaterialTheme.typography.bodyMedium)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // STATS
            Text(text = "Stats", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                p.stats.forEach { stat ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = stat.name, style = MaterialTheme.typography.bodyMedium)
                        Text(text = stat.value.toString(), style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
