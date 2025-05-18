package com.example.ukol2

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ukol2.database.ITripRecordsLocalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class StatisticviewModel @Inject constructor
        (private val repository: ITripRecordsLocalRepository) : ViewModel(){

    private val _statisticUIState: MutableStateFlow<homeUIState> =
        MutableStateFlow(value = homeUIState.Default())

    val statisticUIState = _statisticUIState.asStateFlow()


    var benzin: Int= 0
    var nafta: Int= 0
    var palivo: String=""

    private val _number = MutableStateFlow(0)
    val number = _number.asStateFlow()

    private val _kilometers = MutableStateFlow(0.0)
    val kilometers = _kilometers.asStateFlow()

    fun statistics(){
        numberOfRecords()
        numberOfKilometers()
        tpeOfFuel()
    }
    fun numberOfRecords(){
        viewModelScope.launch {
            repository.getAll().collect { trips ->


                    _number.value = trips.size


            }

        }
        }

    fun numberOfKilometers(){
        viewModelScope.launch {
            repository.getAll().collect { trips ->
                var totalKilometers = 0.0
                trips.forEach { trip ->
                    totalKilometers += trip.distanceKm
                }
                _kilometers.value = totalKilometers
                }

            }
        }

    fun tpeOfFuel(){
        viewModelScope.launch {
            repository.getAll().collect { trips ->
                trips.forEach(){trip ->
                    if (trip.fuelType == "Benzín"){
                        benzin++
                    }else{
                        nafta++
                    }
                }
            }

        }
        if (benzin > nafta){
            palivo = "Benzín"
        }else if(benzin < nafta){
            palivo = "Nafta"
        }else{
            palivo = "Na stejno"
        }
    }

    }






