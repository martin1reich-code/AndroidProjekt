package com.example.flags

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.mendelu.pef.test10_4.database.Flag
import cz.mendelu.pef.test10_4.navigation.INavigationRouter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WelcomeScreen(navigation: INavigationRouter) {
    val viewModel = hiltViewModel<WelcomViewModel>()
    val state = viewModel.welcomeListUIState.collectAsStateWithLifecycle()

    val flags = remember { mutableStateListOf<Flag>() }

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

    Scaffold(
    topBar = {
        TopAppBar(title = {
            Text(text = "list of items")
        })
    },
    floatingActionButton = {
        FloatingActionButton(onClick = {
            navigation.navigateToAddScreen()
        }) { }
    }
) {
    WelcomeScreenContet(paddingValues = it, navigation= navigation, flag= flags)
}
}
@Composable
fun WelcomeScreenContet(paddingValues: PaddingValues, navigation: INavigationRouter, flag: List<Flag>){

    Box(modifier = Modifier.padding(paddingValues)) {
        Button(onClick = {
            navigation.navigateToStatisiticsScreen()
        }, modifier = Modifier.fillMaxWidth()) {
            Text("show flag statistic")
        }
    }

    LazyColumn(modifier = Modifier.padding(paddingValues).padding(vertical = 100.dp, horizontal = 10.dp)) {

        flag.forEach {
            item {
                TaskRow(it) {

                }
                Spacer(modifier = Modifier.height(16.dp))
            }

        }
    }

}

@Composable
fun TaskRow(flag: Flag,
            onRowClick: () -> Unit
){

    Column(modifier = Modifier.clickable { onRowClick() }) {
        Text(text = flag.country)

        Text(text = flag.numberColors.toString() + " colors")


    }

}


