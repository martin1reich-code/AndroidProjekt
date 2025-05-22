package pef.mendelu.exam_20250522.xreich

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.mendelu.pef.database.IKnowledgesLocalRepository
import cz.mendelu.pef.database.Knowledge
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListViewModel @Inject constructor
    (private val repository: IKnowledgesLocalRepository) : ViewModel(){

    private val _listUIState: MutableStateFlow<ListUiState> =
        MutableStateFlow(value = ListUiState.Default())

    val listUIState = _listUIState.asStateFlow()

    fun loadTasks(){
        viewModelScope.launch {
            repository.getAll().collect { tasks ->
                _listUIState.update {
                    ListUiState.Success(tasks)
                }
            }
        }
    }
    fun onClick(knowledge: Knowledge){

        viewModelScope.launch {
            var  numer: Int = knowledge.numberOfClick
            repository.update(knowledge = knowledge.copy(numberOfClick = numer + 1))
        }
    }


}