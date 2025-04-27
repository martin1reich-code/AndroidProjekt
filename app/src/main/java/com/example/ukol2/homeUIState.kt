package com.example.ukol2

import com.example.ukol2.database.TripRecord

sealed class homeUIState {
    class Default : homeUIState()
    class Success(val trips: List<TripRecord>) : homeUIState()
}