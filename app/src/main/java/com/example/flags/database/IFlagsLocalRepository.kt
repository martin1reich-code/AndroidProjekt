package cz.mendelu.pef.test10_4.database

import kotlinx.coroutines.flow.Flow

interface IFlagsLocalRepository {
    suspend fun insert(flag: Flag)
    fun getAll(): Flow<List<Flag>>
}