package pef.mendelu.exam_20250522.xreich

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
import androidx.compose.ui.Modifier
import cz.mendelu.pef.navigation.INavigationRouter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WelcomScreen(
    navigation: INavigationRouter,
){
    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("hlavni obrazovka") }

            )
        },

        ) {
        WelcomContent(it,navigation)
    }
}
@Composable
fun WelcomContent(
    paddingValues: PaddingValues,navigation: INavigationRouter
){
    Column(modifier = Modifier.padding(paddingValues)) {
        Button(
            modifier = Modifier.fillMaxWidth()
            ,onClick = {
                navigation.navigateTolistScreen()
            }) {
            Text("list")
        }

        Button(
            modifier = Modifier.fillMaxWidth()
            ,onClick = {
                navigation.navigateToAddScreen()
            }) {
            Text("add")
        }

    }
}


