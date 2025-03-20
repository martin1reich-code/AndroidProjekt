package cz.mendelu.todo.navigation

interface INavigationRouter {
    fun navigateAddEditTask(id: Long?)
    fun returnBack()
}