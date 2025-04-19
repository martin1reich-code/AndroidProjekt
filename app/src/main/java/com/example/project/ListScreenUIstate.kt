package com.example.project

import cz.mendelu.pef.project.database.Song

sealed class ListScreenUIState {
    class Default : ListScreenUIState()
    class Success(val song: List<Song>) : ListScreenUIState()
}