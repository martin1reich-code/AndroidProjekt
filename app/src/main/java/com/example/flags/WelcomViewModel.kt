package com.example.flags

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import cz.mendelu.pef.test10_4.database.IFlagsLocalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class WelcomViewModel @Inject constructor(private val repository: IFlagsLocalRepository) : ViewModel(){



    private val _welcomeListUIState: MutableStateFlow<Welcom_UIState> =
        MutableStateFlow(value = Welcom_UIState.Default())

    val welcomeListUIState = _welcomeListUIState.asStateFlow()


    fun loadTasks(){
        viewModelScope.launch {
            repository.getAll().collect { tests ->
                _welcomeListUIState.update {
                    Welcom_UIState.Success(tests)
                }
            }
        }
    }

}
