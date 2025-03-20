package cz.mendelu.todo

interface AddEditTaskActions {
    fun onTaskTextChange(text: String)
    fun saveTask()
}