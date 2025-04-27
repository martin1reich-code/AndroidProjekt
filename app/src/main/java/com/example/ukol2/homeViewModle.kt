package com.example.ukol2

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ukol2.database.ITripRecordsLocalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class homeViewModle @Inject constructor
                                        (private val repository: ITripRecordsLocalRepository) : ViewModel(){

    private val _HomeUIState: MutableStateFlow<homeUIState> =
        MutableStateFlow(value = homeUIState.Default())

    val HomeUIState = _HomeUIState.asStateFlow()

    fun loadTasks(){
        viewModelScope.launch {
            repository.getAll().collect { trips ->
                _HomeUIState.update {
                    homeUIState.Success(trips)

                }
            }
        }
    }
}