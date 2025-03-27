package com.example.ukol1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.ukol1.database.Password
import com.example.ukol1.navigation.INavigationRouter


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WelcomScreen(navigation: INavigationRouter) {
    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text(text = "Generuj heslo")
            })
        }
    )  { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            WelcomScreenContent(innerPadding,navigation)
        }
}}


@Composable
fun  WelcomScreenContent(paddingValues: PaddingValues,navigation: INavigationRouter) {
    val viewModel = hiltViewModel<WelcomeViewModel>()

    var number by remember { mutableStateOf("") }
    val passwordSuggestions = List(5) { generateRandomString(8) }
    Spacer(modifier = Modifier.height(16.dp))
    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = number,
            onValueChange = { if (it.length <= 6 )  number = it.filter { char -> char.isDigit() } },
            label = { Text("Číslo/a přídana na konec hesla (1-6 čisel) ") },
            modifier = Modifier.fillMaxWidth()
        )



        Spacer(modifier = Modifier.height(16.dp))
        passwordSuggestions.forEach { pasword ->
            Button(onClick = {
                if (number.length > 0) {
                    viewModel.insert(Password(passwordStart = pasword, passwordEnd = number))
                    navigation.navigateToFinal()
                }else{

                }



            }, modifier = Modifier.fillMaxWidth()) {
                Text(pasword)
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

fun generateRandomString(length: Int): String {
    val chars = ('a'..'z') + ('A'..'Z') + ('0'..'9')
    return (1..length).map { chars.random() }.joinToString("")
}
