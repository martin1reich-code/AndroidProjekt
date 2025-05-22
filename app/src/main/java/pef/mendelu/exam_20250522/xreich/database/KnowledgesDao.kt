package cz.mendelu.pef.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface KnowledgesDao {

    @Insert
    suspend fun insert(knowledge: Knowledge)

    @Query("SELECT * FROM knowledges")
    fun getAll(): Flow<List<Knowledge>>

    @Query("SELECT * FROM knowledges WHERE id = :id")
    suspend fun getById(id: Long): Knowledge



    @Update
    suspend fun update(knowledge: Knowledge)

    @Delete
    suspend fun delete(knowledge: Knowledge)
}