package com.example.remedialucp2.view.uicontroller

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.remedialucp2.view.route.DestinasiEntry
import com.example.remedialucp2.view.route.DestinasiHome

@Composable
fun PetaNavigasi(
    navController: NavHostController = rememberNavController()
) {
    _root_ide_package_.androidx.navigation.NavHost(
        navController = navController,
        startDestination = DestinasiHome.route
    ) {
        composable(DestinasiHome.route) {
            HalamanHome(
                onTambahBuku = { navController.navigate(DestinasiEntry.route) }
            )
        }
        composable(DestinasiEntry.route) {
            HalamanEntry(
                onBack = { navController.popBackStack() }
            )
        }
    }
}