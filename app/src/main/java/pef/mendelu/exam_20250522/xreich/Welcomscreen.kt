package pef.mendelu.exam_20250522.xreich

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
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
                title = { Text("Hlavni obrazovka") }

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
    Column(modifier = Modifier.padding(paddingValues).padding(start = 8.dp, end = 8.dp)) {
        Button(
            shape = RoundedCornerShape(10),
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
            ,onClick = {
                navigation.navigateTolistScreen()
            }) {
            Icon(imageVector = Icons.Default.Menu, contentDescription = null,tint = Color.Black)
            Text("Zobrazit seznam" ,modifier = Modifier.padding(top = 48.dp, bottom = 48.dp ), color = Color.Black)
        }
        Spacer( modifier = Modifier.padding(16.dp))
        Button(onClick = {
                navigation.navigateToAddScreen()
            },
            shape = RoundedCornerShape(10),
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
        ) {
            Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = Color.Black)
            Text("Pridat otazku", modifier = Modifier.padding(top = 48.dp, bottom = 48.dp),color = Color.Black)
        }

    }
}


