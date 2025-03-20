package cz.mendelu.todo.navigation

import androidx.navigation.NavController

class NavigationRouterImplementation(private val navController: NavController) : INavigationRouter {
    override fun navigateAddEditTask(id:Long?) {
        //navController.navigate(Destitnation.AddEditTaskScreen.route + "/" + id)
        if(id != null){
        navController.navigate("${Destitnation.AddEditTaskScreen.route}/${id}")}else{
            navController.navigate(Destitnation.AddEditTaskScreen.route)
        }
    }

    override fun returnBack() {
        navController.popBackStack()
    }

}