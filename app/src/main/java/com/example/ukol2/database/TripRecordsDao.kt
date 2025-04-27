package com.example.ukol2.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TripRecordsDao {

    @Insert
    suspend fun insert(task: TripRecord)

    @Query("SELECT * FROM trip_records")
    fun getAll(): Flow<List<TripRecord>>




}