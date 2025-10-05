package com.example.laikipiatravel.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Hotel
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.laikipiatravel.ui.screens.AttractionsScreen
import com.example.laikipiatravel.ui.screens.HotelsScreen
import com.example.laikipiatravel.ui.screens.HomeScreen
import com.example.laikipiatravel.ui.screens.MapScreen

sealed class Dest(val route: String, val label: String, val icon: @Composable () -> Unit) {
    data object Home : Dest("home", "Home", { Icon(Icons.Outlined.Home, contentDescription = null) })
    data object Attractions : Dest("attractions", "Attractions", { Icon(Icons.Outlined.Place, contentDescription = null) })
    data object Hotels : Dest("hotels", "Hotels", { Icon(Icons.Outlined.Hotel, contentDescription = null) })
    data object Map : Dest("map", "Map", { Icon(Icons.Outlined.Explore, contentDescription = null) })
}

private val bottoms = listOf(Dest.Home, Dest.Attractions, Dest.Hotels, Dest.Map)

@Composable
fun AppRoot() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = { BottomBar(navController) }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Dest.Home.route,
            modifier = Modifier.fillMaxSize(),
        ) {
            composable(Dest.Home.route) { HomeScreen(padding) }
            composable(Dest.Attractions.route) { AttractionsScreen(padding) }
            composable(Dest.Hotels.route) { HotelsScreen(padding) }
            composable(Dest.Map.route) { MapScreen(padding) }
        }
    }
}

@Composable
private fun BottomBar(navController: NavHostController) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val current = backStackEntry?.destination?.route
    NavigationBar {
        bottoms.forEach { dest ->
            val selected = current == dest.route
            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(dest.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = dest.icon,
                label = { Text(dest.label) }
            )
        }
    }
}
