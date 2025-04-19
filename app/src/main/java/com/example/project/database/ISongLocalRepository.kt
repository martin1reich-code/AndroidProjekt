package cz.mendelu.pef.project.database

import kotlinx.coroutines.flow.Flow

interface ISongLocalRepository {
    suspend fun insert(song: Song)
    fun getAll(): Flow<List<Song>>
    suspend fun updateSong(song: Song)

}