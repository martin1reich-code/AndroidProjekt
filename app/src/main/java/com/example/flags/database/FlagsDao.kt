package cz.mendelu.pef.test10_4.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FlagsDao {

    @Insert
    suspend fun insert(flag: Flag)

    @Query("SELECT * FROM Flag")
    fun getAll(): Flow<List<Flag>>



}