package com.example.project

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.mendelu.pef.project.database.ISongLocalRepository
import cz.mendelu.pef.project.database.Song
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListScreenViewModel @Inject constructor(private val repository: ISongLocalRepository) : ViewModel() {

    private val _songListUIState: MutableStateFlow<ListScreenUIState> =
        MutableStateFlow(value = ListScreenUIState.Default())

    val songListUIState = _songListUIState.asStateFlow()

    fun loadTasks(){
        viewModelScope.launch {
            repository.getAll().collect { song ->
                _songListUIState.update {
                    ListScreenUIState.Success(song)
                }
            }
        }
    }


      fun toggleFavorite(song: Song) {
                                    val updatedSong = song.copy(isFavorite = !song.isFavorite)
                                    viewModelScope.launch {
                                    repository.updateSong(updatedSong)
                                    }
                                    }


    fun insert(title: String,artist: String , albumCoverUri: String? ,filePath: String ,isFavorite: Boolean,duration: Long){
        viewModelScope.launch {
            repository.insert(Song(title =title,artist = artist, albumCoverUri = albumCoverUri,filePath = filePath,isFavorite=isFavorite,duration=duration))
        }
    }

    fun update(song: Song) {
        viewModelScope.launch {
            repository.updateSong(song)
        }
    }
}