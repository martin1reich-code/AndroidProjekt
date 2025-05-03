package cz.mendelu.test10_4

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.mendelu.pef.test10_4.database.Blode_test
import cz.mendelu.pef.test10_4.database.IBloodeLocalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class ListViewModel @Inject constructor(private val repository: IBloodeLocalRepository) : ViewModel(){
    private val data = NewTestData()


    private val _testsListUIState: MutableStateFlow<Bloode_listUIState> =
        MutableStateFlow(value = Bloode_listUIState.Default())

    val testListUIState = _testsListUIState.asStateFlow()


    fun loadTasks(){
        viewModelScope.launch {
            repository.getAll().collect { tests ->
                _testsListUIState.update {
                    Bloode_listUIState.Success(tests)
                }
            }
        }
    }

    fun insert(dyastolickz: String, systolicky : String){
        viewModelScope.launch {
            repository.insert(Blode_test(disatolicky = dyastolickz, systolicky = systolicky))
        }
    }

    fun saveTask() {

        viewModelScope.launch {
            repository.insert(data.test)

        }
    }
}
