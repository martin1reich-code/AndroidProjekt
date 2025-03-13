package cz.mendelu.todo.navigation

import androidx.navigation.NavController

class NavigationRouterImplementation(private val navController: NavController) : INavigationRouter {
    override fun navigateAddEditTask() {
        navController.navigate(Destitnation.AddEditTaskScreen.route)
    }

    override fun returnBack() {
        navController.popBackStack()
    }

}