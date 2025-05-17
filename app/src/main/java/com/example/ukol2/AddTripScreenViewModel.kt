package com.example.ukol2

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ukol2.database.ITripRecordsLocalRepository
import com.example.ukol2.navigation.NavigationRouterImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddTripScreenViewModel @Inject constructor
    (private val repository: ITripRecordsLocalRepository) : ViewModel() {
    private val _addTripUIState: MutableStateFlow<AddTripUIState> =
        MutableStateFlow(value = AddTripUIState())

    val addTripUIState = _addTripUIState.asStateFlow()



    fun onTaskTextChanged(type: TripField, text: String) {
        if (type == TripField.FROM_LOCATION){
            _addTripUIState.value = _addTripUIState.value.copy(trip = _addTripUIState.value.trip.copy(fromLocation = text))}

        if (type == TripField.TO_LOCATION){
        _addTripUIState.value = _addTripUIState.value.copy(trip = _addTripUIState.value.trip.copy(toLocation = text))}

        if (type == TripField.DISTANCE_KM){
            _addTripUIState.value = _addTripUIState.value.copy(trip = _addTripUIState.value.trip.copy(distanceKm = text.toDouble()))}

        if (type == TripField.FUEL_PRICE){
            _addTripUIState.value = _addTripUIState.value.copy(trip = _addTripUIState.value.trip.copy(fuelPrice = text.toDouble()))}

        if (type == TripField.NOTE){
            _addTripUIState.value = _addTripUIState.value.copy(trip = _addTripUIState.value.trip.copy(note = text))}
        if (type == TripField.FUEL_TYPE){
            if (text == "BENZIN") {
                _addTripUIState.value =
                    _addTripUIState.value.copy(trip = _addTripUIState.value.trip.copy(fuelType = "Benzín"))
            }else if(text== "NAFTA"){
                _addTripUIState.value =
                    _addTripUIState.value.copy(trip = _addTripUIState.value.trip.copy(fuelType = "Nafta"))
            }
        }
    }

    fun save(): Boolean {
        if(!addTripUIState.value.trip.fromLocation.isBlank() &&
            !addTripUIState.value.trip.toLocation.isBlank() &&
            !(addTripUIState.value.trip.distanceKm==0.0) &&
            !(addTripUIState.value.trip.fuelPrice==0.0) &&
            !(addTripUIState.value.trip.fuelType.isBlank())
            ){
        viewModelScope.launch {
            repository.insert(_addTripUIState.value.trip)
            }
            return true
        }
        else{
         return false
        }
    }

    }






enum class TripField {
    FROM_LOCATION, TO_LOCATION, DISTANCE_KM, FUEL_PRICE, NOTE, FUEL_TYPE
}