package cz.mendelu.pef.navigation

import androidx.navigation.NavController


class NavigationRouterImpl(private val navController: NavController) : INavigationRouter {
    override fun navigateToAddScreen() {
        navController.navigate(Destination.AddScreen.route)
    }

    override fun returnBack() {
        navController.popBackStack()
    }

    override fun navigateTolistScreen() {
        navController.navigate(Destination.ListScreen.route)
    }


}