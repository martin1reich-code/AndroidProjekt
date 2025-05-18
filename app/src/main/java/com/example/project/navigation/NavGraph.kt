package cz.mendelu.pef.project.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.project.DetailScreen
import com.example.project.EditScreen
import com.example.project.FavoriteListScreen
import com.example.project.ListScreen
import com.example.project.SetingsScreen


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

        composable(route = "${Destination.EditScreen.route}/{id}",
            arguments = listOf(
                navArgument("id"){
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) {
            val id = it.arguments?.getLong("id")
            EditScreen(navRouter, id)
        }
        composable(route = Destination.FavoriteListScreen.route) {
            FavoriteListScreen(navRouter)
        }
        composable(route = Destination.SetingsScreen.route) {
            SetingsScreen(navRouter)
        }
        composable(route = "${Destination.DetailScreen.route}/{id}",
            arguments = listOf(
                navArgument("id"){
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ){
            val id = it.arguments?.getLong("id")
            DetailScreen(navRouter, id)
        }


    }



}