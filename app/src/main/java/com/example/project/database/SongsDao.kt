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
    suspend fun updateSong(song: Song)


    @Delete
    suspend fun deleteSong(song: Song)


}