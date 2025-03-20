package cz.mendelu.todo

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.mendelu.todo.database.Task
import cz.mendelu.todo.navigation.INavigationRouter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(navigation: INavigationRouter){
    val viewModel = hiltViewModel<TasksListViewModel>()
    val state= viewModel.taskListUIState.collectAsStateWithLifecycle()

    val tasks = remember { mutableStateListOf<Task>() }

    state.value.let {
        when(it){
            is TaskListUIState.Default -> {
                viewModel.loadTasks()
            }
            is TaskListUIState.Success -> {

                tasks.clear()
                tasks.addAll(it.tasks)
            }
        }
    }


    Scaffold(
        topBar = {
            TopAppBar(title = {

                Text(text= "todo")
            })
        },
         floatingActionButton = {
             FloatingActionButton(onClick = {
                navigation.navigateAddEditTask(null)
             }) {
                 
             }
         }
    ) {
        TasklistScreenContent(paddingValues =  it, tasks = tasks,navigation = navigation)

    }
}
@Composable
fun TasklistScreenContent(paddingValues: PaddingValues, tasks:List<Task>,navigation: INavigationRouter){
    LazyColumn(modifier = Modifier.padding(paddingValues)) {
        tasks.forEach{
            item {
                TaskRow(it) {
                navigation.navigateAddEditTask(it.id)
                }
            }
        }

    }
}
@Composable
fun TaskRow(task: Task,
            onRowClick: () -> Unit){
    Row(modifier = Modifier.clickable { onRowClick() }) {
        Text(text = task.text)
    }

}