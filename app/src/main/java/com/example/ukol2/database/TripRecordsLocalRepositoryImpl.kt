package com.example.ukol2.database

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TripRecordsLocalRepositoryImpl @Inject constructor(private val tipsDao: TripRecordsDao) : ITripRecordsLocalRepository {

    override suspend fun insert(trip: TripRecord) {
        return tipsDao.insert(trip)
    }

    override fun getAll(): Flow<List<TripRecord>> {
        return tipsDao.getAll()
    }



}