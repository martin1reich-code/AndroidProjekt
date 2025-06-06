package com.example.project

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.QuestionMark
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import cz.mendelu.pef.project.database.Song
import cz.mendelu.pef.project.navigation.INavigationRouter


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteListScreen(navigation: INavigationRouter){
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


    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.favorites_title), modifier = Modifier.padding(horizontal = 16.dp)) }
            )
        },bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = false, // podle aktuální obrazovky
                    onClick = { navigation.navigateToListScreen() },
                    icon = { Icon(Icons.Default.MusicNote, contentDescription = stringResource(R.string.nav_home)) },
                    //label = { Text("Domů") }
                )
                NavigationBarItem(
                    selected = true,
                    onClick = { /* navigation.navigateToFavoriteListScreen()*/ },
                    icon = { Icon(Icons.Default.Star, contentDescription = stringResource(R.string.nav_favorites)) },
                    //label = { Text("Hledat") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navigation.navigateToSetingsScreen() },
                    icon = { Icon(Icons.Default.Settings, contentDescription = stringResource(R.string.nav_settings)) },
                    //label = { Text("Profil") }
                )
            }
        }
    ) {
        FavoriteContent(songs = songs, paddingValues = it, navigation = navigation, viewModel=viewModel)
    }
}


@Composable
fun FavoriteContent(
    songs: List<Song>,
    paddingValues: PaddingValues,
    navigation: INavigationRouter,
    viewModel: ListScreenViewModel
) {
    val favoriteSongs = songs.filter { it.isFavorite == true }

    Box(modifier = Modifier.padding(paddingValues)) {

        if (favoriteSongs.isEmpty()) {
            // Zobraz "prázdný stav"
            val context = LocalContext.current
            val imageLoader = ImageLoader.Builder(context)
                .components {
                    add(SvgDecoder.Factory())
                }
                .build()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data("android.resource://${context.packageName}/raw/undrawhearth")
                        .build(),
                    imageLoader = imageLoader,
                    contentDescription = null,
                    modifier = Modifier.size(200.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = stringResource(R.string.isempty),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                items(favoriteSongs) { song ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { navigation.navigateToDetailScreen(song.id) }
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        // Ikona alba nebo zástupná ikona
                        song.albumCoverUri?.let { uri ->
                            AsyncImage(
                                model = uri,
                                contentDescription = stringResource(R.string.album_cover_desc),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .padding(end = 20.dp)
                                    .size(80.dp)
                                    .clip(RoundedCornerShape(16.dp))
                            )
                        } ?: Icon(
                            imageVector = Icons.Filled.QuestionMark,
                            contentDescription = stringResource(R.string.no_cover),
                            modifier = Modifier.size(40.dp)
                        )

                        Text(
                            text = "${song.title} - ${song.artist}",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            modifier = Modifier
                                .align(Alignment.CenterVertically)
                                .weight(1f)
                                .padding(end = 8.dp)
                        )

                        Icon(
                            imageVector = if (song.isFavorite) Icons.Filled.Star else Icons.Filled.StarBorder,
                            contentDescription = if (song.isFavorite)
                                stringResource(R.string.favorite_selected)
                            else stringResource(R.string.favorite_unselected),
                            modifier = Modifier
                                .size(40.dp)
                                .clickable { viewModel.toggleFavorite(song) }
                                .align(Alignment.CenterVertically)
                        )
                    }
                }
            }
        }
    }
}


