package cz.mendelu.pef.test10_4.navigation

import androidx.navigation.NavController

class NavigationRouterImpl(private val navController: NavController) : INavigationRouter {

    override fun navigateToNewBloodeScreen() {

            navController.navigate(Destination.NewBloodeScreen.route)

    }
    override fun navigateToListScreen(){
        navController.navigate(Destination.ListScreen.route)
    }
    override fun returnBack() {
        navController.popBackStack()
    }
}