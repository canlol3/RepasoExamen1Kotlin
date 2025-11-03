package com.example.proyecto_final_android_apuntes.ui.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.proyecto_final_android_apuntes.ui.screens.pokemondetail.PokemonDetailScreen
import com.example.proyecto_final_android_apuntes.ui.screens.pokemonlist.PokemonListScreen
import com.example.proyecto_final_android_apuntes.ui.screens.pokemonlist.PokemonListViewModel

fun NavGraphBuilder.appNavGraph(
navController: NavController,
viewModel: PokemonListViewModel
){
    //pantalla principal
    composable(route= Destinations.PokemonList.route){
        PokemonListScreen(
            onNavigateToDetail = { id ->
                navController.navigate(Destinations.PokemonDetail.createRoute(id))
            },
            viewModel = viewModel,
            onNavigateToAdd = {navController.navigate(Destinations.AddPokemon)}
        )
    }
    //pantalla detail
    composable(
        route= Destinations.PokemonDetail.route,
        arguments = listOf(
            navArgument("id"){
                type = NavType.StringType
            }
        )){ backStackEntry ->
        val id = backStackEntry.arguments?.getString("id") ?: ""
        PokemonDetailScreen(
            id = id,
            onNavigateBack = {
                navController.popBackStack()
            }
        )
    }

}