package com.example.ukol2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.ukol2.navigation.Destination
import com.example.ukol2.navigation.INavigationRouter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(navigation: INavigationRouter){
    val viewModel = hiltViewModel<StatisticviewModel>()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Statistiky")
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


        StatisticsScreenContent(
            paddingValues = it,
            viewModle = viewModel,
        )
    }
}

@Composable
fun StatisticsScreenContent(paddingValues: PaddingValues, viewModle: StatisticviewModel){
    viewModle.statistics()

    val kilometers by viewModle.kilometers.collectAsState()
    val number by viewModle.number.collectAsState()

    Column(
        modifier = Modifier
            .padding(paddingValues)
            .padding(16.dp) // vnitřní padding navíc
    ) {
        Text(
            text = "Počet záznamů: "+ number,
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp)) // mezera mezi řádky

        Text(
            text = "Počet ujetých kilometrů: %.2f".format(kilometers),
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))
        Row {
        Text(
            text = "Nejčastější typ paliva: "+ viewModle.palivo,
            style = MaterialTheme.typography.titleMedium
        )
        if (viewModle.palivo == "Benzín") {
            Icon(imageVector = Icons.Default.ThumbUp, contentDescription = null)
        } else if(viewModle.palivo == "Nafta"){
            Icon(imageVector = Icons.Default.Star, contentDescription = null)
        }}
    }
}