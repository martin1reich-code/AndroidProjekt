package cz.mendelu.todo.navigation



sealed class Destitnation(val route: String) {
    object TaskListScreen : Destitnation("task_list")
    object AddEditTaskScreen : Destitnation(" add_edit")


    }