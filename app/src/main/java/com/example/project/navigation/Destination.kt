package cz.mendelu.pef.project.navigation

sealed class Destination(val route: String) {
    object DetailScreen : Destination("detail")
    object EditScreen : Destination("edit")
    object FavoriteListScreen : Destination("favorite")
    object ListScreen: Destination("list")
    object SetingsScreen : Destination("setings")
}