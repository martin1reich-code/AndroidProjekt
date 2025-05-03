package cz.mendelu.pef.test10_4.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import cz.mendelu.test10_4.ListScreen
import cz.mendelu.test10_4.MainScreen
import cz.mendelu.test10_4.NewBloodeScreen


@Composable
fun NavGraph(
    startDestination: String,
    navHostController: NavHostController = rememberNavController(),
    navRouter: INavigationRouter = remember {
        NavigationRouterImpl(navHostController)
    }
){

    NavHost(navController = navHostController, startDestination = startDestination) {

        composable(route = Destination.ListScreen.route) {
            ListScreen(navRouter)
        }
        composable(route = Destination.MainScreen.route) {
            MainScreen(navRouter)
        }
        composable(route = Destination.NewBloodeScreen.route) {
            NewBloodeScreen(navRouter)
        }

    }



}