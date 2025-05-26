package com.example.project

import android.app.Application
import android.media.MediaPlayer
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import cz.mendelu.pef.project.database.ISongLocalRepository
import cz.mendelu.pef.project.database.Song
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class DetailViewModel @Inject constructor(
    application: Application,
    private val repository: ISongLocalRepository
) : AndroidViewModel(application){
    private val context = application.applicationContext
    private var mediaPlayer: MediaPlayer? = null
    private var progressJob: Job? = null

    private val _detailUIState: MutableStateFlow<DetailUIState> =
        MutableStateFlow(value = DetailUIState())

    val detailUIState = _detailUIState.asStateFlow()

    fun loadTask(id: Long?){
       // if (_detailUIState.value.song.isDefault()) {
            if (id != null) {
                viewModelScope.launch {
                    _detailUIState.value = _detailUIState.value.copy(
                        song = repository.getById(id),
                        //loading = false
                    )

                }
            } else {
                _detailUIState.value = _detailUIState.value.copy(
                    song = Song(title ="",artist = "", albumCoverUri = "",filePath = "",isFavorite=false,duration=0L),
                    //loading = false
                )
            }
        //}
    }


    fun playSong() {
        val song = _detailUIState.value.song
        if (song.filePath.isEmpty()) return

        val uri = Uri.parse(song.filePath)

        try {
            val parcelFileDescriptor = context.contentResolver.openFileDescriptor(uri, "r")
            parcelFileDescriptor?.use { pfd ->
                val fileDescriptor = pfd.fileDescriptor

                mediaPlayer?.release()
                mediaPlayer = MediaPlayer().apply {
                    setDataSource(fileDescriptor)

                    setOnPreparedListener {
                        it.start()
                        _detailUIState.value = _detailUIState.value.copy(isPlaying = true)

                        progressJob?.cancel()
                        progressJob = viewModelScope.launch {
                            while (mediaPlayer?.isPlaying == true) {
                                val duration = mediaPlayer?.duration ?: 1
                                val currentPosition = mediaPlayer?.currentPosition ?: 0
                                val progress = currentPosition.toFloat() / duration
                                _detailUIState.value = _detailUIState.value.copy(playbackProgress = progress)
                                delay(500L)
                            }
                        }
                    }

                    setOnErrorListener { _, what, extra ->
                        Log.e("MediaPlayer", "Error occurred: what=$what, extra=$extra")
                        Toast.makeText(context, "Nelze přehrát soubor", Toast.LENGTH_SHORT).show()
                        true
                    }

                    prepareAsync()
                }
            }
        } catch (e: Exception) {
            Log.e("MediaPlayer", "Exception při přehrávání: ${e.message}")
            Toast.makeText(context, "Chyba při načítání souboru", Toast.LENGTH_SHORT).show()
        }
    }


    fun pauseSong() {
        mediaPlayer?.pause()
        _detailUIState.value = _detailUIState.value.copy(isPlaying = false)
        progressJob?.cancel()
    }

    override fun onCleared() {
        super.onCleared()
        mediaPlayer?.release()
        progressJob?.cancel()
    }
    fun checkIfSongExists(id: Long, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val song = repository.getById(id)
            onResult(song != null)
        }
    }
    fun getPreviousValidSongId(currentId: Long, onResult: (Long?) -> Unit) {
        viewModelScope.launch {
            val previousId = repository.getPreviousValidSongId(currentId)
            onResult(previousId)
        }
    }
    fun navigateToPreviousSong(currentId: Long, onResult: (Long?) -> Unit) {
        viewModelScope.launch {
            val previousId = repository.getPreviousValidSongId(currentId)
            onResult(previousId)
        }
    }
    fun navigateToNextSong(currentId: Long, onResult: (Long?) -> Unit) {
        viewModelScope.launch {
            val nextId = repository.getNextValidSongId(currentId)
            onResult(nextId)
        }
    }



}