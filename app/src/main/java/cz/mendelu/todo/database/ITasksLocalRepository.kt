package cz.mendelu.todo.database

import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

interface ITasksLocalRepository {


    suspend fun insert(task: Task)



    fun getAll(): Flow<List<Task>>
}