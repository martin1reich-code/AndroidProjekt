package com.example.ukol1.navigation

import androidx.navigation.NavController

class NavigationRouterImpl(private val navController: NavController) : INavigationRouter {

    override fun navigateToFinal() {
        navController.navigate(Destination.FinalScreen.route)
    }

    override fun returnBack() {
        navController.popBackStack()
    }
}