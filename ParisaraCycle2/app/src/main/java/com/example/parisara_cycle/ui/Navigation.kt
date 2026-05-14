package com.example.parisara_cycle.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.parisara_cycle.ui.screens.*

@Composable
fun ParisaraCycleNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") { SplashScreen(navController) }
        composable("login") { LoginScreen(navController) }
        composable("register") { RegisterScreen(navController) }
        composable("home") { HomeScreen(navController) }
        composable("safe_route") { SafeRouteScreen(navController) }
        composable("report_hazard") { ReportHazardScreen(navController) }
        composable("eco_stats") { EcoStatsScreen(navController) }
        composable("buddy_ride") { BuddyRideScreen(navController) }
        composable("pit_stop") { PitStopScreen(navController) }
        composable("ai_assistant") { AIAssistantScreen(navController) }
        composable("profile") { ProfileScreen(navController) }
    }
}
