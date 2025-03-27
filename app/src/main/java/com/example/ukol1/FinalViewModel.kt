
package com.example.ukol1

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ukol1.database.IPasswordRepository
import com.example.ukol1.database.Password

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FinalViewModel  @Inject constructor(private val repository: IPasswordRepository) : ViewModel() {
    private val _finalPassword = MutableStateFlow<String>("")
    val finalPassword: StateFlow<String> get() = _finalPassword


    fun loadPassword() {
        viewModelScope.launch {
            val password = repository.getPassword()

            _finalPassword.value = "${password.passwordStart}${password.passwordEnd}"
        }
    }

}