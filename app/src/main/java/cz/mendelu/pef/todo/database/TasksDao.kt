package cz.mendelu.pef.todo.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TasksDao {

    @Insert
    suspend fun insert(task: Task)

    @Query("SELECT * FROM tasks")
    fun getAll(): Flow<List<Task>>



}