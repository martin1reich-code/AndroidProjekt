package com.example.ukol1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ukol1.database.IPasswordRepository
import com.example.ukol1.database.Password

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WelcomeViewModel  @Inject constructor(private val repository: IPasswordRepository) : ViewModel() {



    fun insert(password: Password) {
        viewModelScope.launch {
            repository.insert(password)
        }
    }



}