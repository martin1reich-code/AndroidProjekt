package cz.mendelu.pef.project.navigation

import androidx.navigation.NavController

class NavigationRouterImpl(private val navController: NavController) : INavigationRouter {
    override fun navigateToListScreen() {
        navController.navigate(Destination.ListScreen.route)
    }

    override fun navigateToDetailScreen(id: Long?) {
        if (id != null) {
            navController.navigate("${Destination.DetailScreen.route}/${id}")
        } else {
            navController.navigate(Destination.DetailScreen.route)
        }

    }

    override fun navigateToEditScreen(id: Long?) {
        if (id != null) {
            navController.navigate("${Destination.EditScreen.route}/${id}")
        } else {
            navController.navigate(Destination.EditScreen.route)
        }
    }

    override fun navigateToFavoriteListScreen() {
        navController.navigate(Destination.FavoriteListScreen.route)
    }

    override fun navigateToSetingsScreen() {
        navController.navigate(Destination.SetingsScreen.route)
    }


    override fun returnBack() {
        navController.popBackStack()

    }
}