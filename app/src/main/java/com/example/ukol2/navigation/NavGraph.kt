package cz.mendelu.pef.todo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.ukol2.AddTripScreen
import com.example.ukol2.HomeScreen
import com.example.ukol2.StatisticsScreen
import com.example.ukol2.navigation.INavigationRouter
import com.example.ukol2.navigation.NavigationRouterImpl
import com.example.ukol2.navigation.Destination

@Composable
fun NavGraph(
    startDestination: String,
    navHostController: NavHostController = rememberNavController(),
    navRouter: INavigationRouter = remember {
        NavigationRouterImpl(navHostController)
    }
){

    NavHost(navController = navHostController, startDestination = startDestination) {

        composable(route = Destination.HomeScreen.route) {
            HomeScreen(navRouter)
        }


        composable(route = Destination.AddTripScreen.route) {
            AddTripScreen(navRouter)
        }

        composable(route = Destination.StatisticsScreen.route) {
            StatisticsScreen(navRouter)
        }
    }

}