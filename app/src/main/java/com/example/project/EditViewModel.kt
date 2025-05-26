package com.example.project

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import cz.mendelu.pef.project.database.ISongLocalRepository
import cz.mendelu.pef.project.database.Song
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditViewModel @Inject constructor
    (private val repository: ISongLocalRepository) : ViewModel() {

    private val _editlUIState: MutableStateFlow<DetailUIState> =
        MutableStateFlow(value = DetailUIState())

    val editlUIState = _editlUIState.asStateFlow()

    fun loadTask(id: Long?){
        // if (_detailUIState.value.song.isDefault()) {
        if (id != null) {
            viewModelScope.launch {
                _editlUIState.value = _editlUIState.value.copy(
                    song = repository.getById(id),
                    //loading = false
                )

            }
        } else {
            _editlUIState.value = _editlUIState.value.copy(
                song = Song(title ="",artist = "", albumCoverUri = "",filePath = "",isFavorite=false,duration=0L),
                //loading = false
            )
        }
        //}
    }



    fun removeSong(){
        viewModelScope.launch {
            repository.delete(_editlUIState.value.song)
        }
    }
    fun update(song: Song) {
        viewModelScope.launch {
            repository.update(song)
        }
    }
    fun onTextChanged(type: String, text: String) {

        if (type == "tit"){
            _editlUIState.value = _editlUIState.value.copy(song = _editlUIState.value.song.copy(title = text))

        }
        if (type == "art"){
            _editlUIState.value = _editlUIState.value.copy(song = _editlUIState.value.song.copy(artist = text))

        }



    }



    }


