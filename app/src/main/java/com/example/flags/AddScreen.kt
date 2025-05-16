package com.example.flags

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import cz.mendelu.pef.test10_4.navigation.INavigationRouter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddScreen(navigation: INavigationRouter) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "add itme")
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
        Addcontent(it,navigation)
    }

}

@Composable
fun Addcontent(paddingValues: PaddingValues, navigation: INavigationRouter){
    val viewModel = hiltViewModel<AddViewModel>()

    var country by rememberSaveable { mutableStateOf("") }

    var number by rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier.padding(paddingValues)) {
        OutlinedTextField(
            value = country,
            onValueChange = {
                country = it

            },label = { Text("Country") }
        )

        OutlinedTextField(
            value = number,
            onValueChange = {if (it.matches(Regex("^\\d*$")))
                number = it

            },label = { Text("Numbre of colors in flag") },
        )

        Button(onClick = {
            if(country.isNotBlank() && number.isNotBlank()){
            viewModel.insert(country = country, number= number.toInt())
            navigation.returnBack()}else{

            }

        }) {
            Text("Save task")
        }

    }
}
