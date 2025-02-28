package cz.mendelu.pef.todo.navigation

import androidx.navigation.NavController

class NavigationRouterImpl(private val navController: NavController) : INavigationRouter {

    override fun navigateToAddEditTask() {
        navController.navigate(Destination.AddEditTaskScreen.route)
    }

    override fun returnBack() {
        navController.popBackStack()
    }
}