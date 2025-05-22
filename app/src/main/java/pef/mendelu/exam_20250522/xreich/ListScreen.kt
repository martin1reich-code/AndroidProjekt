package pef.mendelu.exam_20250522.xreich

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.util.TableInfo
import cz.mendelu.pef.database.Knowledge
import cz.mendelu.pef.navigation.INavigationRouter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    navigation: INavigationRouter,
){

    val viewModel = hiltViewModel<ListViewModel>()

    val state = viewModel.listUIState.collectAsStateWithLifecycle()

    val knowledges = remember { mutableStateListOf<Knowledge>() }

    state.value.let {
        when(it) {
            is ListUiState.Default -> {
                viewModel.loadTasks()
            }
            is ListUiState.Success -> {
                // dostal jsem seznam
                knowledges.clear()
                knowledges.addAll(it.knowledge)
            }
        }

    }
    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("list") },navigationIcon = {
                    IconButton(onClick = {
                        navigation.returnBack()
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                }

            )
        },

        ) {
        ListContent(it,knowledges,viewModel)
    }
}
@Composable
fun ListContent(
    paddingValues: PaddingValues,
    knowledges: List<Knowledge>,
    actions: ListViewModel,
){

    LazyColumn(modifier = Modifier.padding(paddingValues)) {
        knowledges.forEach {
            item {
                TaskRow(
                    knowledge = it,
                    onRowClick = {
                        //navigation.navigateToAddEditTask(it.id)
                        actions.onClick(it)
                    },

                )
            }
        }
    }
}

@Composable
fun TaskRow(
    knowledge: Knowledge,
    onRowClick: () -> Unit,

){
    Row(modifier = Modifier
        .fillMaxWidth()
        .clickable { onRowClick() }
        .padding(
            start = 16.dp,
            end = 16.dp,
            top = 8.dp,
            bottom = 8.dp
        ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column{
        Text("otazka: "+knowledge.question )

        Text("odpoved: "+knowledge.answer )
        Text("cislo kliknuti: "+knowledge.numberOfClick )}}
    }



