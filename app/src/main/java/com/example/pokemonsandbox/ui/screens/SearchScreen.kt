package com.example.pokemonsandbox.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.pokemonsandbox.MainViewModel

// Search a pokemon character

@Composable
fun SearchScreen(viewModel: MainViewModel)
{
    val pokemon = viewModel.pokemon

    // Call API
    viewModel.searchPokemon("Ditto")

    // Display pokemon details once loaded
    pokemon?.let {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
        ){

            Text(pokemon.id.toString())
            Text(pokemon.name)
            Text("Height: ${pokemon.height}")
            Text("Weight: ${pokemon.weight}")
        }
    }
}