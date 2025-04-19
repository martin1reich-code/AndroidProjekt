package com.example.project

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cz.mendelu.pef.project.navigation.INavigationRouter
import cz.mendelu.pef.project.navigation.NavigationRouterImpl


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(navigation: INavigationRouter,id: Long?){



    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("ID") },navigationIcon = {
                    IconButton(onClick = {
                        navigation.returnBack()
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                // Navigace na obrazovku pro přidání nové skladby
                // navigation.navigateToAddSong()
            }) {
                Icon(Icons.Default.Add, contentDescription = "Přidat skladbu")
            }
        }
    ) {
        DetailContent(it)
    }




}


@Composable
fun DetailContent(paddingValues: PaddingValues){
    Box(modifier = Modifier.padding(paddingValues)) {
        Text("ahoj")
}}

