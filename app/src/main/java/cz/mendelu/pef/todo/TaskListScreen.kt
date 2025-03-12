package cz.mendelu.pef.todo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import cz.mendelu.pef.todo.database.TasksDatabase
import cz.mendelu.pef.todo.database.TasksLocalRepositoryImpl

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(){

   val viewModel = hiltViewModel<TasksListViewModel>()

    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text(text = "Todo")
            })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                viewModel.insert()
            }) { }
        }
    ) {
        TaskListScreenContent(it)
    }

}

@Composable
fun TaskListScreenContent(paddingValues: PaddingValues){
    Column(modifier = Modifier.padding(paddingValues)) {
        Text(text = "TODO tady bude seznam")
    }

}