package com.example.ukol2.database

import kotlinx.coroutines.flow.Flow

interface ITripRecordsLocalRepository {
    suspend fun insert(task: TripRecord)
    fun getAll(): Flow<List<TripRecord>>

}