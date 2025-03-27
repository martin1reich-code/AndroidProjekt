package com.example.ukol1.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ukol1.WelcomScreen
import com.example.ukol1.FinalScreen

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
            WelcomScreen(navRouter)
        }

        composable(route = Destination.FinalScreen.route){
            FinalScreen(navRouter)
        }
    }

}