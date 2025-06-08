package com.example.project

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.AlertDialog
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
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import cz.mendelu.pef.project.navigation.INavigationRouter


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(navigation: INavigationRouter,id: Long?){
    val viewModel = hiltViewModel<EditViewModel>()

    LaunchedEffect(id) {
        viewModel.loadTask(id)
    }



    val state = viewModel.editlUIState.collectAsStateWithLifecycle()



        var showDialog by remember { mutableStateOf(false) }

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(R.string.edit_title)) },
                    navigationIcon = {
                        IconButton(onClick = { navigation.returnBack() }) {
                            Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                        }
                    },
                    actions = {
                        IconButton(onClick = {
                            showDialog = true // Zobraz dialog
                        }) {
                            Icon(
                                imageVector = Icons.Outlined.Delete,
                                contentDescription = stringResource(R.string.delete_song)
                            )
                        }
                    }
                )
            }
        ) {
            EditContent(it, viewModel, state.value, navigation)

            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = { Text(stringResource(R.string.delete_confirmation_title)) },
                    text = { Text(stringResource(R.string.delete_confirmation_text)) },
                    confirmButton = {
                        Button(onClick = {
                            viewModel.removeSong()
                            navigation.navigateToListScreen()
                            showDialog = false
                        }) {
                            Text(stringResource(R.string.delete_confirm))
                        }
                    },
                    dismissButton = {
                        Button(onClick = {
                            showDialog = false
                        }) {
                            Text(stringResource(R.string.delete_cancel))
                        }
                    }
                )
            }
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
    val albumCoverUri = remember { mutableStateOf(data.song.albumCoverUri ?: "") }
    LaunchedEffect(data.song.albumCoverUri) {
        if (!data.song.albumCoverUri.isNullOrEmpty()) {
            albumCoverUri.value = data.song.albumCoverUri ?: ""
        }
    }

    Column(modifier = Modifier
        .padding(paddingValues)
        .padding(16.dp)) {

        OutlinedTextField(
            value = data.song.title,
            onValueChange = { viewModel.onTextChanged("tit",it) },
            label = { Text(stringResource(R.string.song_title)) },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = data.song.artist,
            onValueChange = { viewModel.onTextChanged("art",it) },
            label = { Text(stringResource(R.string.song_artist)) },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        ImagePickerField(albumCoverUri)



        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val updatedSong = data.song.copy(
                title = data.song.title,
                artist = data.song.artist,
                albumCoverUri = albumCoverUri.value
            )
            viewModel.update(updatedSong) // volání funkce ve ViewModelu
            navigation.returnBack()
        }, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.save_changes))
        }
    }
}

@Composable
fun ImagePickerField(albumCoverUri: MutableState<String>) {
    val context = LocalContext.current
    val contentResolver = context.contentResolver


    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
        onResult = { uri ->
            uri?.let {
                // Trvalé oprávnění k URI
                contentResolver.takePersistableUriPermission(
                    it,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
                albumCoverUri.value = it.toString()
            }
        }
    )

    Column {
        Button(onClick = {
            launcher.launch(arrayOf("image/*"))
        }, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.select_image))
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (albumCoverUri.value.isNotEmpty()) {
            AsyncImage(
                model = albumCoverUri.value,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
        }

    }

}


