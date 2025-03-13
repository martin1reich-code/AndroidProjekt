package cz.mendelu.todo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cz.mendelu.todo.navigation.INavigationRouter
import cz.mendelu.todo.navigation.NavigationRouterImplementation

@OptIn(ExperimentalMaterial3Api::class)


@Composable
fun AddEditTaskScreen(navigation: INavigationRouter){
    Scaffold (
        topBar = {
            TopAppBar(title = {

                Text(text= "ADD/EDIT")
            }, navigationIcon = {
                IconButton(onClick = {
                    navigation.returnBack()
                }) {

                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)

                }
            })

    },


    ){
        AddEditTasklistScreenContent(it)
    }

}
@Composable
fun AddEditTasklistScreenContent(paddingValues: PaddingValues){
    Column(modifier = Modifier.padding(paddingValues)) {
        Text (text="tdy bude formular")

    }
}