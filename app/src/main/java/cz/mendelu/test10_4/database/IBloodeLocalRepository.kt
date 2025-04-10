package cz.mendelu.pef.test10_4.database

import kotlinx.coroutines.flow.Flow

interface IBloodeLocalRepository {
    suspend fun insert(blodetest: Blode_test)
    fun getAll(): Flow<List<Blode_test>>
}