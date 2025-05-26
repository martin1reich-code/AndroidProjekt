package cz.mendelu.pef.project.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SongsDao {

    @Insert
    suspend fun insert(song: Song)

    @Query("SELECT * FROM songs")
    fun getAll(): Flow<List<Song>>
    @Update
    suspend fun update(song: Song)


    @Delete
    suspend fun deleteSong(song: Song)

    @Query("SELECT * FROM songs WHERE id = :id")
    suspend fun getById(id: Long): Song

    @Delete
    suspend fun delete(song: Song)

    @Query("SELECT id FROM songs WHERE id < :currentId ORDER BY id DESC LIMIT 1")
    suspend fun getPreviousValidSongId(currentId: Long): Long?

    @Query("SELECT MAX(id) FROM songs")
    suspend fun getMaxSongId(): Long?


}