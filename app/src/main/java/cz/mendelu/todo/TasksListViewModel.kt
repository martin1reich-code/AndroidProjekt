package cz.mendelu.todo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.mendelu.todo.database.ITasksLocalRepository
import cz.mendelu.todo.database.Task
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TasksListViewModel @Inject constructor(private val repository: ITasksLocalRepository): ViewModel() {

    private  val _taskListUIState: MutableStateFlow<TaskListUIState> =
        MutableStateFlow(value =  TaskListUIState.Default())

    val taskListUIState = _taskListUIState.asStateFlow()

    fun loadTasks(){
        viewModelScope.launch {
            repository.getAll().collect{ tasks ->
                _taskListUIState.update {
                    TaskListUIState.Success(tasks)
                }
            }
        }
    }

    fun insert(){
        viewModelScope.launch {
            repository.insert(Task("Test"))
        }
    }
}