package cz.mendelu.pef.test10_4.navigation

sealed class Destination(val route: String) {
    object MainScreen : Destination("main")
    object NewBloodeScreen : Destination("newBoolede")
    object ListScreen: Destination("list")
}