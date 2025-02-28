package cz.mendelu.pef.todo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import cz.mendelu.pef.todo.AddEditTaskScreen
import cz.mendelu.pef.todo.TaskListScreen

@Composable
fun NavGraph(
    startDestination: String,
    navHostController: NavHostController = rememberNavController(),
    navRouter: INavigationRouter = remember {
        NavigationRouterImpl(navHostController)
    }
){

    NavHost(navController = navHostController, startDestination = startDestination) {

        composable(route = Destination.TaskListScreen.route) {
            TaskListScreen()
        }

        composable(route = Destination.AddEditTaskScreen.route){
            AddEditTaskScreen()
        }


    }


}