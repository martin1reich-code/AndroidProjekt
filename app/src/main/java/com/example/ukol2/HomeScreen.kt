package com.example.ukol2

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.AccountBox
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ukol2.database.TripRecord
import com.example.ukol2.navigation.INavigationRouter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navigation: INavigationRouter){


    val viewModel = hiltViewModel<homeViewModle>()
    val state = viewModel.HomeUIState.collectAsStateWithLifecycle()

    val trips = remember { mutableStateListOf<TripRecord>() }

    state.value.let {
        when(it){
            is homeUIState.Default -> {
                viewModel.loadTasks()
            }

            is homeUIState.Success -> {

                trips.clear()
                trips.addAll(it.trips)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Hlavní stránka")
                },
                actions = {
                    IconButton(onClick = {
                        navigation.navigateToStatistics()
                    }) {
                        Icon(imageVector = Icons.Outlined.AccountBox, contentDescription = null)
                    }
                },
                )
        },floatingActionButton = {
            FloatingActionButton(onClick = {
                navigation.navigateToAddTrip()
            }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = null)
            }
        },
    ){


        HomeScreenContent(
            paddingValues = it,
            trips = trips,
            navigation= navigation
            )
    }
}

@Composable
fun HomeScreenContent(
    paddingValues: PaddingValues,
    trips: List<TripRecord>,
    navigation: INavigationRouter,

){

    LazyColumn(modifier = Modifier.padding(paddingValues)) {
        trips.forEach {
            item {
                TaskRow(
                    trips = it)

                }

            }
        }
    }



@Composable
fun TaskRow(trips: TripRecord,


){
    val colors = listOf(Color.Red, Color.Green, Color.Blue, Color.Green, Color.Cyan, Color.Magenta, Color.LightGray, Color.DarkGray)
    val randomColor = colors.random()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 32.dp)

        ,
        verticalAlignment = Alignment.CenterVertically,
       // horizontalArrangement = Arrangement.SpaceBetween
    ) {


            Column{
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(color = randomColor, shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(

                        text = trips.fromLocation.first().uppercaseChar().toString(),
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

                Text(
                    modifier = Modifier.weight(1f),
                    text = trips.fromLocation + " - " + trips.toLocation + "\n" + trips.distanceKm + " km, " + trips.fuelPrice + " kč",
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2
                )


        Column {
            if (trips.fuelType == "Benzín") {
                Icon(imageVector = Icons.Default.ThumbUp, contentDescription = null)
            } else {
                Icon(imageVector = Icons.Default.Star, contentDescription = null)
            }
        }
    }
    Spacer(modifier = Modifier.height(8.dp))

}