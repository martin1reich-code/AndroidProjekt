package cz.mendelu.test10_4

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.mendelu.pef.test10_4.database.Blode_test
import cz.mendelu.pef.test10_4.navigation.INavigationRouter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(navigation: INavigationRouter){

    val viewModel = hiltViewModel<ListViewModel>()
    val state = viewModel.testListUIState.collectAsStateWithLifecycle()

    val tests = remember { mutableStateListOf<Blode_test>() }

    state.value.let {
        when(it){
            is Bloode_listUIState.Default -> {
                viewModel.loadTasks()
            }

            is Bloode_listUIState.Success -> {

                tests.clear()
                tests.addAll(it.tests)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Seznam zanaznam")
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navigation.returnBack()
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                })
        }
    )
    { ListScreenContent(paddingValues = it,
        blodetests=tests,
        navigation = navigation)
    }}

@Composable
fun ListScreenContent(
    paddingValues: PaddingValues,
    blodetests: List<Blode_test>,
    navigation: INavigationRouter
){

    LazyColumn(modifier = Modifier.padding(paddingValues)) {
        blodetests.forEach {
            item {
                TaskRow(it) {

                }
                Spacer(modifier = Modifier.height(16.dp))
            }

        }
    }

}

@Composable
fun TaskRow(blodetest: Blode_test,
            onRowClick: () -> Unit
){

    Column(modifier = Modifier.clickable { onRowClick() }) {
        Text(text = blodetest.systolicky)

        Text(text = blodetest.disatolicky)


    }

}