package cz.mendelu.pef.todo.navigation

sealed class Destination(val route: String) {
    object TaskListScreen : Destination("task_list")
    object AddEditTaskScreen : Destination("add_edit")
}