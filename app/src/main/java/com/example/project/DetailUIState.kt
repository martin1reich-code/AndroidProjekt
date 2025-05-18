package com.example.project


import cz.mendelu.pef.project.database.Song

/*
UI state je vzdy data class a vsechny atributy jsou v
konstruktoru.
Duvod: data class ma metodu copy(). Takze je mozne objekt jednoduse kopirovat.
 */
data class DetailUIState(
    var song: Song = Song(title ="",artist = "", albumCoverUri = "",filePath = "",isFavorite=false,duration=0L),
    val isPlaying: Boolean = false,
    val playbackProgress: Float = 0f // mezi 0.0 a 1.0
)