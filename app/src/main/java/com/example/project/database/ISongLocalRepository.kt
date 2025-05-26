package cz.mendelu.pef.project.database

import kotlinx.coroutines.flow.Flow

interface ISongLocalRepository {
    suspend fun insert(song: Song)
    fun getAll(): Flow<List<Song>>
    suspend fun update(song: Song)
    suspend fun getById(id: Long): Song
    suspend fun delete(song: Song)
    suspend fun getPreviousValidSongId(currentId: Long): Long?
    suspend fun getNextValidSongId(currentId: Long): Long?

}