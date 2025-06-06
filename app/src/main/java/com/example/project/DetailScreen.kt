package com.example.project

import android.media.MediaPlayer
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import cz.mendelu.pef.project.database.Song
import cz.mendelu.pef.project.navigation.INavigationRouter
import cz.mendelu.pef.project.navigation.NavigationRouterImpl


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(navigation: INavigationRouter,id: Long?){
    val viewModel = hiltViewModel<DetailViewModel>()

    LaunchedEffect(id) {
        viewModel.loadTask(id)
    }



    val state = viewModel.detailUIState.collectAsStateWithLifecycle()




    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = state.value.song.title, modifier = Modifier.padding(horizontal = 16.dp),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis ) },navigationIcon = {
                    IconButton(onClick = {
                        viewModel.pauseSong()
                        navigation.navigateToListScreen()
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                },actions = {
                    IconButton(onClick = {
                        viewModel.pauseSong()
                        navigation.navigateToEditScreen(state.value.song.id)
                    }) {
                        Icon(imageVector = Icons.Outlined.MoreVert, contentDescription = null)
                    }
                },

                )
        },

    ) {
        DetailContent(it,viewModel,navigation)
    }




}




@Composable
fun DetailContent(
    paddingValues: PaddingValues,
    viewModel: DetailViewModel = hiltViewModel() // přístup k songu i funkcím
    ,navigation: INavigationRouter

) {
    val state = viewModel.detailUIState.collectAsStateWithLifecycle()
    val song = state.value.song

    val isPlaying = state.value.isPlaying
    val progress = state.value.playbackProgress





    Column(
        modifier = Modifier
            .padding(paddingValues)
            .padding(16.dp)
            .fillMaxSize()
    ) {
        // 1. Obrázek (album cover)
        song.albumCoverUri?.let { uri ->
            AsyncImage( // coil-compose dependency
                model = uri,
                contentDescription = stringResource(R.string.album_cover),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(20.dp))
            )
        } ?: Text(stringResource(R.string.image_not_available))

        Spacer(modifier = Modifier.padding(16.dp))
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Text(song.title,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis )
            Text(song.artist,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis )}
        Spacer(modifier = Modifier.padding(8.dp))

        // 3. Progress bar
        LinearProgressIndicator(
            progress = { progress }, // 0.0f - 1.0f
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )

        // 4. Info čas
        /*Text(
            text = "${(progress * song.duration / 1000).toInt()}s / ${song.duration / 1000}s",
            modifier = Modifier.padding(top = 4.dp)
        )*/
        Spacer(modifier = Modifier.padding(8.dp))
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = {
                if(song.id > 0){
                    viewModel.navigateToPreviousSong(song.id) { previousId ->
                        if (previousId != null) {
                            viewModel.pauseSong()
                            navigation.navigateToDetailScreen(previousId)
                        } else {
                            //Toast.makeText(context, "Žádná předchozí skladba neexistuje", Toast.LENGTH_SHORT).show()
                        }
                    }
                }else{

                }
            },modifier = Modifier.size(60.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.SkipPrevious,
                    contentDescription = stringResource(R.string.previous_song),
                    modifier = Modifier.fillMaxSize()
                )
            }

            IconButton(onClick = {
                if (isPlaying) viewModel.pauseSong() else viewModel.playSong()

            },
                modifier = Modifier.size(100.dp)
            ) {
                Icon(
                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                    contentDescription = //if (isPlaying) "Pozastavit" else "Přehrát"
                    stringResource(if (isPlaying) R.string.pause_song else R.string.play_song),
                    modifier = Modifier.fillMaxSize()
                )
            }

            IconButton(
                onClick = {
                    viewModel.navigateToNextSong(song.id) { nextId ->
                        if (nextId != null) {
                            viewModel.pauseSong()
                            navigation.navigateToDetailScreen(nextId)
                        } else {
                            //Toast.makeText(context, "Žádná další skladba neexistuje", Toast.LENGTH_SHORT).show()
                        }
                    }
                },modifier = Modifier.size(60.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.SkipNext,
                    contentDescription = stringResource(R.string.next_song),
                    modifier = Modifier.fillMaxSize()
                )
            }
        }



    }
}

