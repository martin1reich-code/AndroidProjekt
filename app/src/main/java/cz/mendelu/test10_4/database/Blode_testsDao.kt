package cz.mendelu.pef.test10_4.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface Blode_testsDao {

    @Insert
    suspend fun insert(blodetest: Blode_test)

    @Query("SELECT * FROM Blode_test")
    fun getAll(): Flow<List<Blode_test>>



}