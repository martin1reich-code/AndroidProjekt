package cz.mendelu.todo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavGraph
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import cz.mendelu.todo.AddEditTaskScreen
import cz.mendelu.todo.TaskListScreen

@Composable
fun NavGraph(
    startDestination : String,
    navHostController: NavHostController= rememberNavController(),
    navRouter: INavigationRouter = remember {
        NavigationRouterImplementation(navHostController)
    }
){
    NavHost(navController = navHostController, startDestination = startDestination){

        composable(route = Destitnation.TaskListScreen.route){
            TaskListScreen(navRouter)
        }
        composable ( route = "${Destitnation.AddEditTaskScreen.route}/{id}",
            arguments = listOf(
                navArgument("id"){
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )){
            val id = it.arguments?.getLong("id")
            AddEditTaskScreen(navRouter,id)
        }

        composable(route = Destitnation.AddEditTaskScreen.route){
            AddEditTaskScreen(navRouter, null)
        }

    }

}