package com.example.pokemonsandbox

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokemonsandbox.data.PokemonApi
import com.example.pokemonsandbox.data.dao.Pokemon
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainViewModel :  ViewModel() {
    var pokemon by mutableStateOf<Pokemon?>(null)

    private val api = Retrofit.Builder()
        .baseUrl("https://pokeapi.co/") // API hostname
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(PokemonApi::class.java) // Interface

    init {
       //  initializations go here
    }

    fun searchPokemon(name: String) {
        // Launch co-routine
        viewModelScope.launch {
            pokemon = api.searchPokemon(name)
        }
    }

}