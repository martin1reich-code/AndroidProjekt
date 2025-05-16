package com.example.flags

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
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

}