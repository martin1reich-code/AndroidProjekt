package com.example.ukol2.navigation

import androidx.navigation.NavController

class NavigationRouterImpl(private val navController: NavController) : INavigationRouter {
    override fun navigateToHome() {
        navController.navigate(Destination.HomeScreen.route)
    }

    override fun navigateToAddTrip() {
        navController.navigate(Destination.AddTripScreen.route)
    }

    override fun navigateToStatistics() {
        navController.navigate(Destination.StatisticsScreen.route)
    }


    override fun returnBack() {
        navController.popBackStack()
    }
}