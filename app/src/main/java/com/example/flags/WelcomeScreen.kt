package com.example.flags

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cz.mendelu.pef.test10_4.navigation.INavigationRouter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WelcomeScreen(navigation: INavigationRouter) {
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
    WelcomeScreenContet(paddingValues = it, navigation= navigation)
}
}
@Composable
fun WelcomeScreenContet(paddingValues: PaddingValues, navigation: INavigationRouter){

    Box(modifier = Modifier.padding(paddingValues)) {
        Button(onClick = {
            navigation.navigateToStatisiticsScreen()
        }, modifier = Modifier.fillMaxWidth()) {
            Text("show flag statistic")
        }
    }
}