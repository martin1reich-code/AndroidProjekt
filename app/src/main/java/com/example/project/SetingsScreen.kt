package com.example.project

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cz.mendelu.pef.project.navigation.INavigationRouter
import cz.mendelu.pef.project.navigation.NavigationRouterImpl
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SetingsScreen(navigation: INavigationRouter){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Nastaveni") }
            )
        },bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = false, // podle aktuální obrazovky
                    onClick = { navigation.navigateToListScreen() },
                    icon = { Icon(Icons.Default.MusicNote, contentDescription = "Domů") },
                    //label = { Text("Domů") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navigation.navigateToFavoriteListScreen() },
                    icon = { Icon(Icons.Default.Star, contentDescription = "Oblíbené") },
                    //label = { Text("Hledat") }
                )
                NavigationBarItem(
                    selected = true,
                    onClick = { /* navigation.navigateToSetingsScreen() */},
                    icon = { Icon(Icons.Default.Settings, contentDescription = "nastavení") },
                    //label = { Text("Profil") }
                )
            }
        }
    ) {
        SettingsContent(it)
    }
}

@Composable
fun SettingsContent(paddingValues: PaddingValues){

}