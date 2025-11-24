package com.example.pc2_moviles_20100816.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import com.example.pc2_moviles_20100816.screens.RegistroScreen
import com.example.pc2_moviles_20100816.screens.ListadoScreen

@Composable
fun AppNavigation(navController: NavHostController) {

    NavHost(navController = navController, startDestination = "registro") {

        composable("registro") {
            RegistroScreen(navController)
        }

        composable("listado") {
            ListadoScreen(navController)
        }
    }
}
