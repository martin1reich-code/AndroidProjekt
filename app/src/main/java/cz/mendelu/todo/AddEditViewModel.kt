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
class AddEditViewModel @Inject constructor
    (private val repository: ITasksLocalRepository): ViewModel(),AddEditTaskActions {

    private  val _AddEditUIState: MutableStateFlow<AddEditTaskUIState> =
        MutableStateFlow(value =  AddEditTaskUIState.Loading())

    val addEditUIState = _AddEditUIState.asStateFlow()

    private val data = AddEditTaskData()

    override fun onTaskTextChange(text: String) {
        data.task.text= text

        _AddEditUIState.update{
            AddEditTaskUIState.DataChange(data)
        }
    }

    override fun saveTask() {
        // todo

        viewModelScope.launch {
            repository.insert(data.task)
            _AddEditUIState.update {
                AddEditTaskUIState.TaskSaved()
            }
        }
    }


}