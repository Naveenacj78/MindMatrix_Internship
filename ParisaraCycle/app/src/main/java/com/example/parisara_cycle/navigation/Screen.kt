package com.example.parisara_cycle.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Main : Screen("main")
    
    // Bottom Nav Screens
    object Home : Screen("home")
    object EcoStats : Screen("eco_stats")
    object BuddyRide : Screen("buddy_ride")
    object Profile : Screen("profile")
    
    // Feature Screens
    object ReportHazard : Screen("report_hazard")
    object SafeRouteNavigation : Screen("safe_route_navigation")
    object PitStopFinder : Screen("pit_stop_finder")
    object AIAssistant : Screen("ai_assistant")
}
