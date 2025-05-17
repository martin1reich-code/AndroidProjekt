package com.example.ukol2

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.text.input.KeyboardType
import com.example.ukol2.navigation.INavigationRouter


import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.LayoutModifier
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTripScreen(navigation: INavigationRouter){

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Novy zaznam")
                },navigationIcon = {
                    IconButton(onClick = {
                        navigation.returnBack()
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                }
                )
        }
    ){


        AddTripScreenContent(
            paddingValues = it,
            navigation= navigation,
            )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTripScreenContent(paddingValues: PaddingValues,navigation: INavigationRouter){
    Column(modifier = Modifier.padding(paddingValues)) {

    val viewModel = hiltViewModel<AddTripScreenViewModel>()
    val state = viewModel.addTripUIState.collectAsStateWithLifecycle()



    val fromLocation = remember { mutableStateOf("") }
    val toLocation = remember { mutableStateOf("") }
    val distanceKm = remember { mutableStateOf("") }
    val fuelPrice = remember { mutableStateOf("") }
    val note = remember { mutableStateOf("") }
    val expanded = remember { mutableStateOf(false) }
    val selectedFuelType = remember { mutableStateOf<FuelType?>(null) }


    OutlinedTextField(
        value = state.value.trip.fromLocation,
        onValueChange = { viewModel.onTaskTextChanged(TripField.FROM_LOCATION,it) },
        label = { Text("Místo od") },
        isError = state.value.trip.toLocation.isBlank(),
        modifier = Modifier.fillMaxWidth()
    )

    OutlinedTextField(
        value = state.value.trip.toLocation,
        onValueChange = { viewModel.onTaskTextChanged(TripField.TO_LOCATION,it) },
        label = { Text("Místo do") },
        isError = state.value.trip.toLocation.isBlank(),
        modifier = Modifier.fillMaxWidth()
    )

    OutlinedTextField(
        value = state.value.trip.distanceKm.toString(),
        onValueChange = { if (it.matches(Regex("^\\d*\\.?\\d*\$"))) viewModel.onTaskTextChanged(type =  TripField.DISTANCE_KM, text =  it) },
        label = { Text("Počet km") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        isError = state.value.trip.distanceKm == 0.0,
        modifier = Modifier.fillMaxWidth()
    )

    OutlinedTextField(
        value = state.value.trip.fuelPrice.toString(),
        onValueChange = { if (it.matches(Regex("^\\d*\\.?\\d*\$"))) viewModel.onTaskTextChanged(type =  TripField.FUEL_PRICE, text =  it)},
        label = { Text("Cena paliva (Kč)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        isError = state.value.trip.fuelPrice == 0.0,
        modifier = Modifier.fillMaxWidth()
    )

    // Fuel Type Dropdown
    ExposedDropdownMenuBox(
        expanded = expanded.value,
        onExpandedChange = { expanded.value = !expanded.value }
    ) {
        OutlinedTextField(
            readOnly = true,
            value = selectedFuelType.value?.name ?: "",
            onValueChange = {},
            label = { Text("Typ paliva") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded.value) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth(),
            isError = selectedFuelType.value == null
        )

        ExposedDropdownMenu(
            expanded = expanded.value,
            onDismissRequest = { expanded.value = false }
        ) {
            FuelType.values().forEach { fuelType ->
                DropdownMenuItem(
                    text = { Text(fuelType.name) },
                    onClick = {
                        selectedFuelType.value = fuelType
                        expanded.value = false
                        viewModel.onTaskTextChanged(type =  TripField.FUEL_TYPE, text =  fuelType.toString())
                    }
                )
            }
        }
    }

    OutlinedTextField(
        value = state.value.trip.note ?: "",
        onValueChange = { viewModel.onTaskTextChanged(type =  TripField.NOTE, text =  it) },
        label = { Text("Poznámka") },
        maxLines = 6,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 100.dp)
    )
        val context = LocalContext.current
    Button(
        onClick = {
           val returnT: Boolean= viewModel.save()
            if (returnT) {
                navigation.returnBack()
            }else{
                Toast.makeText(context, "Prosím, vyplň všechna červená pole.", Toast.LENGTH_SHORT).show()
            }
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Uložit")
    }

}
}
