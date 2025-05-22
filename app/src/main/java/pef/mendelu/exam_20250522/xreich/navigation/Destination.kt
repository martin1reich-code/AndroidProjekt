package cz.mendelu.pef.navigation

sealed class Destination(val route: String) {
    object ListScreen : Destination("task_list")
    object AddScreen : Destination("add_edit")
    object WelcomScreen : Destination("welcom")

}