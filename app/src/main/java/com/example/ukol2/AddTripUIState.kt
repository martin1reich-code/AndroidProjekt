package com.example.ukol2

import com.example.ukol2.database.TripRecord


data class AddTripUIState(
    var trip: TripRecord = TripRecord(fromLocation = "", fuelPrice = 0.0, toLocation = "", distanceKm = 0.0, note = "", fuelType = ""),
    var taskTextError: Int? = null,
    var loading: Boolean = true,
    var taskSaved: Boolean = false,
    var taskDeleted: Boolean = false
)
