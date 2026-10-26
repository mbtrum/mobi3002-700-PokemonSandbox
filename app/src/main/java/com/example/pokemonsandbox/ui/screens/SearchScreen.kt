package com.example.pokemonsandbox.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.pokemonsandbox.MainViewModel
import kotlin.collections.iterator
import kotlin.io.iterator
import kotlin.text.iterator

// Search a pokemon character

@Composable
fun SearchScreen(viewModel: MainViewModel)
{
    val pokemon = viewModel.pokemon

    // Call API
    viewModel.searchPokemon("Ditto")

    // Display pokemon details once loaded
    pokemon?.let {

        // get a high quality image to display based on the PokeAPI character id.
        val imageUrl = "https://raw.githubusercontent.com/HybridShivam/Pokemon/master/assets/images/${it.id.toString().padStart(4, '0')}.png"


        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
        ){

            // Display Pokemon Image (hosted online)
            AsyncImage(
                model = imageUrl,  // URL from PokeApi
                contentDescription = "a description of image",
                modifier = Modifier.size(200.dp)
            )

            Text(pokemon.id.toString())
            Text(pokemon.name)
            Text("Height: ${pokemon.height}")
            Text("Weight: ${pokemon.weight}")
        }
    }
}