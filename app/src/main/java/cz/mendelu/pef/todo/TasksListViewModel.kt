package cz.mendelu.pef.todo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.mendelu.pef.todo.database.ITasksLocalRepository
import cz.mendelu.pef.todo.database.Task
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TasksListViewModel @Inject constructor(private val repository: ITasksLocalRepository) : ViewModel() {

    fun insert(){
        viewModelScope.launch {
            repository.insert(Task("Test"))
        }
    }
}