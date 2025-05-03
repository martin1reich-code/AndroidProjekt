package cz.mendelu.test10_4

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
fun NewBloodeScreen(navigation: INavigationRouter) {
    val viewModel = hiltViewModel<ListViewModel>()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Novy zanaznam")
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
        NewBloodeScreenconten(it,viewModel,navigation)
    }

}

@Composable
fun NewBloodeScreenconten(paddingValues: PaddingValues, viewModel: ListViewModel,navigation: INavigationRouter){
    var sys by rememberSaveable { mutableStateOf("") }

    var dys by rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier.padding(paddingValues)) {
        OutlinedTextField(
            value = sys,
            onValueChange = {
                sys = it

            }
        )

        OutlinedTextField(
            value = dys,
            onValueChange = {
                dys = it

            }
        )

        Button(onClick = {

            viewModel.insert(dyastolickz = dys, systolicky = sys)
            navigation.navigateToListScreen()

        }) {
            Text("Save task")
        }

    }
}


