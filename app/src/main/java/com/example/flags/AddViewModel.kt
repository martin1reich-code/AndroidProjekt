package com.example.flags

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.mendelu.pef.test10_4.database.Flag

import cz.mendelu.pef.test10_4.database.IFlagsLocalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class AddViewModel @Inject constructor(private val repository: IFlagsLocalRepository) : ViewModel(){

    fun insert(country: String, number : Int){
        viewModelScope.launch {
            repository.insert(Flag(country = country, numberColors = number))
        }
    }


}
