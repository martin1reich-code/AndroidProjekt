package com.example.project
import android.net.Uri
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import cz.mendelu.pef.project.database.Song
import cz.mendelu.pef.project.navigation.NavigationRouterImpl
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api

import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.mendelu.pef.project.navigation.INavigationRouter
import androidx.activity.compose.rememberLauncherForActivityResult as rememberLauncherForActivityResult1


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(navigation: INavigationRouter) {
    val viewModel = hiltViewModel<ListScreenViewModel>()



    val state = viewModel.songListUIState.collectAsStateWithLifecycle()

    val songs = remember { mutableStateListOf<Song>() }

    state.value.let {
        when(it){
            is ListScreenUIState.Default -> {
                viewModel.loadTasks()
            }

            is ListScreenUIState.Success -> {
                // todo mam seznam z databaze
                songs.clear()
                songs.addAll(it.song)
            }
        }
    }


    var showBottomSheet by remember { mutableStateOf(false) }

    var pickedFileUri by remember { mutableStateOf<Uri?>(null) }

    val launcher = rememberLauncherForActivityResult1(
        contract = ActivityResultContracts.OpenDocument(),
        onResult = { uri ->
            pickedFileUri = uri
            // Tady můžeš třeba uložit Uri do databáze nebo předat dál
        }
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Hudba") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                // Navigace na obrazovku pro přidání nové skladby
                // navigation.navigateToAddSong()
                showBottomSheet= true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Přidat skladbu")
            }
        }
    ) {
        ListContent(songs = songs, paddingValues = it, navigation = navigation, viewModel=viewModel)
    }





    if (showBottomSheet) {
        AddSongBottomSheet(
            onConfirm = { title, artist ->

                viewModel.insert(title =title,artist = artist, albumCoverUri = null,
                    filePath = pickedFileUri.toString(),isFavorite=false,duration=25555555)

                showBottomSheet = false
            },
            onPickFile = {
                // Otevři file picker, např. pomocí ActivityResultLauncher
                launcher.launch(arrayOf("audio/mpeg"))
            },
            onDismiss = {
                showBottomSheet = false
            }
        )
    }









}
@Composable
fun ListContent(songs: List<Song>, paddingValues: PaddingValues,navigation: INavigationRouter, viewModel: ListScreenViewModel) {
    val cislo = intArrayOf(1, 2, 3, 4, 5).toList()
    Box(modifier = Modifier.padding(paddingValues)) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        items(songs) { song ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        navigation.navigateToDetailScreen(song.id)
                    }
                    .padding(start = 16.dp, end = 50.dp, top = 16.dp, bottom = 16.dp),
                horizontalArrangement = Arrangement.Start
            ) {
                Icon(// taby bude ta fotka alba/zastupnej obrázek
                    imageVector = Icons.Outlined.Favorite, // můžeš změnit na jinou ikonu
                    contentDescription = "Song Icon",
                    modifier = Modifier
                        .size(30.dp)
                        .padding(end = 8.dp)
                )
                Text(text = song.title + " - "+ song.artist,maxLines = 1,
                    overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp))
                Icon(
                    imageVector = if (song.isFavorite) Icons.Filled.Star else Icons.Outlined.Star,
                    contentDescription = if (song.isFavorite) "Vybráno" else "Nevybráno",
                    modifier = Modifier
                        .size(30.dp)
                        .clickable { viewModel.toggleFavorite(song) }



                )

            }
        }
    }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSongBottomSheet(
    onConfirm: (title: String, artist: String) -> Unit,
    onPickFile: () -> Unit,
    onDismiss: () -> Unit
) {
    var title by rememberSaveable { mutableStateOf("") }
    var artist by rememberSaveable { mutableStateOf("") }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "Nová skladba",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Název skladby") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = artist,
                onValueChange = { artist = it },
                label = { Text("Interpret") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onPickFile,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Vybrat soubor ze zařízení")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    onConfirm(title, artist)
                    onDismiss()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Potvrdit")
            }
        }
    }
}


