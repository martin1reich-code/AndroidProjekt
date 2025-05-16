package cz.mendelu.pef.test10_4.navigation

import androidx.navigation.NavController

class NavigationRouterImpl(private val navController: NavController) : INavigationRouter {

    override fun navigateToAddScreen() {

            navController.navigate(Destination.AddScreen.route)

    }
    override fun navigateToStatisiticsScreen(){
        navController.navigate(Destination.StatisticScreen.route)
    }
    override fun returnBack() {
        navController.popBackStack()
    }
}