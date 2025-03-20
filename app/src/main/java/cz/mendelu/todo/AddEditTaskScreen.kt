package cz.mendelu.todo

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.mendelu.todo.navigation.INavigationRouter
import cz.mendelu.todo.navigation.NavigationRouterImplementation

@OptIn(ExperimentalMaterial3Api::class)


@Composable
fun AddEditTaskScreen(navigation: INavigationRouter,
                      id: Long?){
val vieModle= hiltViewModel<AddEditViewModel>()
    val state = vieModle.addEditUIState.collectAsStateWithLifecycle()
    var data by remember { mutableStateOf(AddEditTaskData()) }
    state.value.let{
        when(it){
            is AddEditTaskUIState.DataChange -> {
                data = it.data
            }
            is AddEditTaskUIState.Loading -> {
                TODO()
            }
            is AddEditTaskUIState.TaskSaved -> {
                navigation.returnBack()
            }
        }
    }
    Log.i("AddEditTaskScreen", id.toString())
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
        AddEditTasklistScreenContent(paddingValues = it,
            data = data, actions = vieModle)
    }

}


@Composable
fun AddEditTasklistScreenContent(paddingValues: PaddingValues,data: AddEditTaskData, actions: AddEditTaskActions){
    var text by rememberSaveable { mutableStateOf("") }
    Column(modifier = Modifier.padding(paddingValues)) {
        OutlinedTextField(
            value = text,
            onValueChange = {
                text = it
                actions.onTaskTextChange(it)
            })

            Button(onClick={
                    actions.saveTask()
            }){
                Text("Save task")
            }


    }
}