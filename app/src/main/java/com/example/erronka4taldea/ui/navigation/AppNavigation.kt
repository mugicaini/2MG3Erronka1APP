package com.example.erronka4taldea.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import com.example.erronka4taldea.ui.bezeroak.BezeroakScreen
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.erronka4taldea.data.model.Erabiltzailea
import com.example.erronka4taldea.data.model.Rolak
import com.example.erronka4taldea.ui.biltegia.BiltegiaScreen
import com.example.erronka4taldea.ui.login.LoginScreen
import com.example.erronka4taldea.ui.mahaiak.MahaiakScreen


@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    var erabiltzailea by remember { mutableStateOf<Erabiltzailea?>(null) }

    fun saioaItxi() {
        erabiltzailea = null
        navController.navigate(Pantailak.LOGIN) {
            popUpTo(navController.graph.id) { inclusive = true }
        }
    }

    NavHost(navController = navController, startDestination = Pantailak.LOGIN) {

        composable(Pantailak.LOGIN) {
            LoginScreen(
                onLoginOk = { erab ->
                    erabiltzailea = erab
                    val helmuga = if (erab.rol == Rolak.ZERBITZARIA) Pantailak.MAHAIAK else Pantailak.BILTEGIA
                    navController.navigate(helmuga) {
                        popUpTo(Pantailak.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Pantailak.MAHAIAK) {
            MahaiakScreen(
                izena = erabiltzailea?.izena ?: "",
                onSaioaItxi = { saioaItxi() },
                onMahaiaAukeratu = { mahaia ->
                    navController.navigate(Pantailak.bezeroak(mahaia.id, mahaia.kapazitate_max))
                }
            )
        }
        composable(
            route = Pantailak.BEZEROAK,
            arguments = listOf(
                navArgument("mahaiaId") { type = NavType.IntType },
                navArgument("kapazitatea") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val mahaiaId = backStackEntry.arguments?.getInt("mahaiaId") ?: 0
            val kapazitatea = backStackEntry.arguments?.getInt("kapazitatea") ?: 0

            BezeroakScreen(
                mahaiaId = mahaiaId,
                kapazitatea = kapazitatea,
                onAtzera = { navController.popBackStack() },
                onBaieztatu = { kopurua -> }     // ← en el siguiente paso: guardar en la API
            )
        }

        composable(Pantailak.BILTEGIA) {
            BiltegiaScreen(
                izena = erabiltzailea?.izena ?: "",
                onSaioaItxi = { saioaItxi() }
            )
        }
    }
}