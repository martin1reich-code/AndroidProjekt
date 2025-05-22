package pef.mendelu.exam_20250522.xreich

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cz.mendelu.pef.navigation.INavigationRouter
import pef.mendelu.exam_20250522.xreich.ui.theme.Purple40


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
            Text("list" ,modifier = Modifier.padding(top = 48.dp, bottom = 48.dp ))
        }
        Spacer( modifier = Modifier.padding(16.dp))
        Button(
            modifier = Modifier.fillMaxWidth()
            ,onClick = {
                navigation.navigateToAddScreen()
            },
        ) {
            Text(text= "add", modifier = Modifier.padding(top = 48.dp, bottom = 48.dp ))
        }

    }
}


