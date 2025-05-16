package com.example.flags

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.mendelu.pef.test10_4.database.Flag
import cz.mendelu.pef.test10_4.navigation.Destination
import cz.mendelu.pef.test10_4.navigation.INavigationRouter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticScreen(navigation: INavigationRouter) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "statistic")
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navigation.returnBack()
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                })
        }
    ){
        StatisticConent(it,navigation)
    }
}
@Composable
fun StatisticConent(paddingValues: PaddingValues, navigation: INavigationRouter){
    val viewModel = hiltViewModel<WelcomViewModel>()
    val state = viewModel.welcomeListUIState.collectAsStateWithLifecycle()

    val flags = remember { mutableStateListOf<Flag>() }
    var numberContry: Int = 0
    var numberColers: Int = 0
    state.value.let {
        when(it){
            is Welcom_UIState.Default -> {
                viewModel.loadTasks()
            }

            is Welcom_UIState.Success -> {

                flags.clear()
                flags.addAll(it.flags)
            }
        }
    }

    fun getNumbers(){

        flags.forEach(){ flag ->
            numberContry++
            numberColers= numberColers+ flag.numberColors


        }

    }
    getNumbers()
    Box(modifier = Modifier.padding(paddingValues)) {
        Column {  Text("Total number of country " + numberContry.toString())
            Text("Total number of colours in all Flags " + numberColers.toString())}


    }
}