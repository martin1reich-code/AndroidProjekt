package cz.mendelu.pef.project.navigation

interface INavigationRouter {
    fun navigateToListScreen()
    fun navigateToDetailScreen(id: Long?)
    fun navigateToEditScreen()
    fun navigateToFavoriteListScreen()
    fun navigateToSetingsScreen()
    fun returnBack()
}