package com.campusdigitalfp.filmoteca.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.campusdigitalfp.filmoteca.screens.AboutScreen
import com.campusdigitalfp.filmoteca.screens.FilmDataScreen
import com.campusdigitalfp.filmoteca.screens.FilmEditScreen
import com.campusdigitalfp.filmoteca.screens.FilmListScreen

@Composable
fun Navigation(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "list") {
        composable("list") { FilmListScreen(navController) }
        composable("about") { AboutScreen(navController) }
        composable(
            route = "data/{filmIndex}",
            arguments = listOf(navArgument("filmIndex") { type = NavType.IntType })
        ) { backStackEntry ->
            val filmIndex = backStackEntry.arguments?.getInt("filmIndex") ?: 0
            FilmDataScreen(
                navController = navController,
                filmIndex = filmIndex
            )
        }
        composable(
            route = "edit/{filmIndex}",
            arguments = listOf(navArgument("filmIndex") { type = NavType.IntType })
        ) { backStackEntry ->
            val filmIndex = backStackEntry.arguments?.getInt("filmIndex") ?: 0
            FilmEditScreen(
                navController = navController,
                filmIndex = filmIndex
            )
        }
    }
}