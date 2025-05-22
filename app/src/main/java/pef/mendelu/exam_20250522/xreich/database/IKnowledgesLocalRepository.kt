package cz.mendelu.pef.database

import kotlinx.coroutines.flow.Flow

interface IKnowledgesLocalRepository {
    suspend fun insert(knowledge: Knowledge)
    fun getAll(): Flow<List<Knowledge>>
    //suspend fun changeTaskState(id: Long, state: Boolean)
    suspend fun update(knowledge: Knowledge)

    suspend fun getById(id: Long): Knowledge
}