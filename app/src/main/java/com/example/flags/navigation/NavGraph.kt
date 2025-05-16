package cz.mendelu.pef.test10_4.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.flags.AddScreen
import com.example.flags.StatisticScreen
import com.example.flags.WelcomeScreen



@Composable
fun NavGraph(
    startDestination: String,
    navHostController: NavHostController = rememberNavController(),
    navRouter: INavigationRouter = remember {
        NavigationRouterImpl(navHostController)
    }
){

    NavHost(navController = navHostController, startDestination = startDestination) {

        composable(route = Destination.WelcomeScreen.route) {
            WelcomeScreen(navRouter)
        }
        composable(route = Destination.AddScreen.route) {
            AddScreen(navRouter)
        }
        composable(route = Destination.StatisticScreen.route) {
            StatisticScreen(navRouter)
        }

    }



}