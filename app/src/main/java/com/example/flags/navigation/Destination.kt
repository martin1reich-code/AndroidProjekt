package cz.mendelu.pef.test10_4.navigation

sealed class Destination(val route: String) {
    object WelcomeScreen : Destination("welcom")
    object AddScreen : Destination("add")
    object StatisticScreen: Destination("statistic")
}