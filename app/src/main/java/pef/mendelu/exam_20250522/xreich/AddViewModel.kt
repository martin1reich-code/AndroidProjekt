package pef.mendelu.exam_20250522.xreich

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import cz.mendelu.pef.database.IKnowledgesLocalRepository

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddViewModel @Inject constructor
    (private val repository: IKnowledgesLocalRepository) : ViewModel() {

    private val _addUIState: MutableStateFlow<AddUIState> =
        MutableStateFlow(value = AddUIState())

    val addUIState = _addUIState.asStateFlow()



     fun onTextChanged(text: String,type:String) {
         if (type =="question"){
        _addUIState.value =
            _addUIState.value.copy(
                knowlege = _addUIState.value.knowlege.copy(question = text),
                taskTextError = null
            )
    }else{
             _addUIState.value =
                 _addUIState.value.copy(
                     knowlege = _addUIState.value.knowlege.copy(answer = text),
                     taskTextError = null
                 )
         }

     }
    fun saveTask(): Boolean {
        if (_addUIState.value.knowlege.question.isNotEmpty() && _addUIState.value.knowlege.answer.isNotEmpty()) {
            viewModelScope.launch {

                    repository.insert(_addUIState.value.knowlege)

                _addUIState.value = _addUIState.value.copy(taskSaved = true)
            }
            return true
        } else {
            //_addUIState.value = _addUIState.value.copy(taskTextError = R.string.cannot_be_empty)
            return false
        }

    }
    }