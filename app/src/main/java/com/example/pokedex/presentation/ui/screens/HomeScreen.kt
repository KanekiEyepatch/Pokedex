package com.example.pokedex.presentation.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pokedex.presentation.ui.components.PokemonCard
import com.example.pokedex.presentation.ui.components.SearchBar
import com.example.pokedex.presentation.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    navController: NavController
) {
    val viewModel = remember { HomeViewModel() }

    val isLoading by viewModel.isLoading.collectAsState()
    val query by viewModel.searchQuery.collectAsState()
    val list by viewModel.filteredList.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadPokemonList()
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SearchBar(
            query = query,
            onQueryChange = { viewModel.onSearch(it) }
        )

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(list) { pokemon ->
                    PokemonCard(pokemon = pokemon) {
                        navController.navigate("details/${pokemon.name}")
                    }
                }
            }
        }
    }
}
