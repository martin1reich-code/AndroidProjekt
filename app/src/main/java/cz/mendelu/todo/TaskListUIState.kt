package cz.mendelu.todo

import cz.mendelu.todo.database.Task

sealed class TaskListUIState {
    class Default : TaskListUIState()
    class Success(val tasks : List<Task>) : TaskListUIState()
}