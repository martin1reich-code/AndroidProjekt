package com.example.ukol2.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.ukol2.FuelType

@Entity(tableName = "trip_records")
data class TripRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fromLocation: String,
    val toLocation: String,
    val distanceKm: Double,
    val fuelPrice: Double,
    val fuelType: String,
    val note: String? = null
)
