package com.example.superheroes.ui

import HeroesList
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.superheroes.R
import com.example.superheroes.data.HeroesRepository
import com.example.superheroes.ui.HeroesList   // ✔ Import CORRECTO

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuperheroesApp() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) }
            )
        }
    ) { padding ->
        HeroesList(
            heroes = HeroesRepository.heroes,
            modifier = Modifier.padding(padding)
        )
    }
}
