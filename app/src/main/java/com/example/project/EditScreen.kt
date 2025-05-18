package com.example.project

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.mendelu.pef.project.navigation.INavigationRouter


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(navigation: INavigationRouter,id: Long?){
    val viewModel = hiltViewModel<EditViewModel>()

    LaunchedEffect(id) {
        viewModel.loadTask(id)
    }



    val state = viewModel.editlUIState.collectAsStateWithLifecycle()


    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Editace" ) },navigationIcon = {
                    IconButton(onClick = {
                        navigation.returnBack()
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                },actions = {
                    IconButton(onClick = {
                        viewModel.removeSong()
                        navigation.navigateToListScreen()
                    }) {
                        Icon(imageVector = Icons.Outlined.Delete, contentDescription = null)
                    }
                },

                )
        },

        ) {
        EditContent(it,viewModel,state.value,navigation)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditContent(
    paddingValues: PaddingValues,
    viewModel: EditViewModel = hiltViewModel(),
    data: DetailUIState,
    navigation: INavigationRouter
) {
    // Lokální stav pro editaci



    Column(modifier = Modifier
        .padding(paddingValues)
        .padding(16.dp)) {

        OutlinedTextField(
            value = data.song.title,
            onValueChange = { viewModel.onTextChanged("tit",it) },
            label = { Text("Název skladby") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = data.song.artist,
            onValueChange = { viewModel.onTextChanged("art",it) },
            label = { Text("Interpret") },
            modifier = Modifier.fillMaxWidth()
        )



        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val updatedSong = data.song.copy(
                title = data.song.title,
                artist = data.song.artist,
                //albumCoverUri = albumCoverUri.value
            )
            viewModel.update(updatedSong) // volání funkce ve ViewModelu
            navigation.returnBack()
        }) {
            Text("Uložit změny")
        }
    }
}