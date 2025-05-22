package cz.mendelu.pef.navigation

import androidx.navigation.NavController

interface INavigationRouter {
    fun navigateToAddScreen()
    fun returnBack()
    fun navigateTolistScreen()


}