package cz.mendelu.todo

sealed class AddEditTaskUIState {
    class Loading: AddEditTaskUIState()
    class DataChange(val data: AddEditTaskData): AddEditTaskUIState()
    class TaskSaved : AddEditTaskUIState()

}