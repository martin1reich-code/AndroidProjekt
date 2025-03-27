package com.example.ukol1

import android.text.Layout
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.ukol1.navigation.INavigationRouter
import java.lang.reflect.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinalScreen(navigation: INavigationRouter){
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Vygenerovane heslo")
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navigation.returnBack()
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                })
        }
    )
    { innerPadding ->
        Box(modifier = androidx.compose.ui.Modifier.padding(innerPadding)) {
            FinalScreenContent(innerPadding,navigation)
        }
}}

@Composable
fun FinalScreenContent(paddingValues: PaddingValues, navigation: INavigationRouter){
    val viewModel = hiltViewModel<FinalViewModel>()
    val finalPassword by viewModel.finalPassword.collectAsState()

    Column(modifier = androidx.compose.ui.Modifier.padding(start = 20.dp)) {
        Text(
            text = "Vaše výsledné heslo je: $finalPassword ."

        )
    }


    LaunchedEffect(Unit) {
        viewModel.loadPassword()
    }
}