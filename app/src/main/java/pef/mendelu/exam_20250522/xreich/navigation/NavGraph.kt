package cz.mendelu.pef.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.toRoute
import pef.mendelu.exam_20250522.xreich.AddEditTaskScreen
import pef.mendelu.exam_20250522.xreich.ListScreen
import pef.mendelu.exam_20250522.xreich.WelcomScreen


@Composable
fun NavGraph(
    startNavigation: String,
    navHostController: NavHostController = rememberNavController(),
    navRouter: INavigationRouter = remember {
        NavigationRouterImpl(navHostController)
    }
) {

    NavHost(navController = navHostController, startDestination = startNavigation) {
        composable(route = Destination.AddScreen.route){
            AddEditTaskScreen(navRouter)
        }
        composable(route = Destination.ListScreen.route){
            ListScreen(navRouter)
        }
        composable(route = Destination.WelcomScreen.route){
            WelcomScreen(navRouter)
        }


    }




}