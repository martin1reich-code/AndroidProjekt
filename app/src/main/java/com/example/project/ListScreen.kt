package com.example.project
import android.content.Intent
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.QuestionMark
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.Alignment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import cz.mendelu.pef.project.navigation.INavigationRouter
import androidx.activity.compose.rememberLauncherForActivityResult as rememberLauncherForActivityResult1

import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import kotlinx.coroutines.delay


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(navigation: INavigationRouter) {
    val viewModel = hiltViewModel<ListScreenViewModel>()
    val state = viewModel.songListUIState.collectAsStateWithLifecycle()
    val songs = remember { mutableStateListOf<Song>() }
    var searchText by remember { mutableStateOf("") }
    var isSearching by remember { mutableStateOf(false) }

    state.value.let {
        when(it){
            is ListScreenUIState.Default -> {
                viewModel.loadTasks()
            }

            is ListScreenUIState.Success -> {

                songs.clear()
                songs.addAll(it.song)
            }
        }
    }
    val filteredSongs = if (searchText.isBlank()) {
        songs
    } else {
        songs.filter { it.title.contains(searchText, ignoreCase = true) }
    }


    var showBottomSheet by remember { mutableStateOf(false) }
    val showAnimation = remember { mutableStateOf(false) }

    var pickedFileUri by remember { mutableStateOf<Uri?>(null) }
    val context = LocalContext.current

    val launcher = rememberLauncherForActivityResult1(
        contract = ActivityResultContracts.OpenDocument(),
        onResult = { uri ->
            uri?.let {
                // Trvalé oprávnění pro přístup i po restartu
                context.contentResolver.takePersistableUriPermission(
                    it,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
                pickedFileUri = it
            }
        }
    )

    if (showBottomSheet) {
        AddSongBottomSheet(
            onConfirm = { title, artist ->
                pickedFileUri?.let { uri ->
                    viewModel.insert(
                        title = title,
                        artist = artist,
                        albumCoverUri = "android.resource://com.example.project/${R.drawable.images}",
                        filePath = uri.toString(),  // bezpečně uložené jako String
                        isFavorite = false,
                        duration = 25555555
                    )
                }
                showAnimation.value = true
                showBottomSheet = false
            },
            onPickFile = {
                // Spustí výběr souboru (pouze audio)
                launcher.launch(arrayOf("audio/*"))
            },
            onDismiss = {
                showBottomSheet =false

            },selectedFileUri = pickedFileUri
        )
    }


    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    if (isSearching) {
                        TextField(
                            value = searchText,
                            onValueChange = { searchText = it },
                            placeholder = { Text(stringResource(R.string.search)) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    } else {
                        Text(
                            stringResource(R.string.music),
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { isSearching = !isSearching }) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Hledat", modifier = Modifier.padding(end = 16.dp)

                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                showBottomSheet = true
            }) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.add_song_title))
            }
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = { /* navigation.navigateToListScreen() */ },
                    icon = { Icon(Icons.Default.MusicNote, contentDescription = stringResource(R.string.nav_home)) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navigation.navigateToFavoriteListScreen() },
                    icon = { Icon(Icons.Default.Star, contentDescription = stringResource(R.string.nav_favorites)) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navigation.navigateToSetingsScreen() },
                    icon = { Icon(Icons.Default.Settings, contentDescription = stringResource(R.string.nav_settings)) }
                )
            }
        }
    ) { padding ->
        ListContent(
            songs = filteredSongs,
            paddingValues = padding,
            navigation = navigation,
            viewModel = viewModel,
            showAnimation = showAnimation
        )
    }
}





@Composable
fun ListContent(songs: List<Song>, paddingValues: PaddingValues,navigation: INavigationRouter, viewModel: ListScreenViewModel,
                showAnimation: MutableState<Boolean>
) {
    val cislo = intArrayOf(1, 2, 3, 4, 5).toList()
    if (showAnimation.value) {
        SongAddedAnimation {
            showAnimation.value = false

        }
    }else{
    Box(modifier = Modifier.padding(paddingValues)) {
        if (songs.isEmpty()) {
            val context = LocalContext.current
            val imageLoader = ImageLoader.Builder(context)
                .components {
                    add(SvgDecoder.Factory())
                }
                .build()
            // 🖼️ Zobrazení obrázku a textu, když je seznam prázdný
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data("android.resource://${context.packageName}/raw/undrawsvg")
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
        items(songs) { song ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        navigation.navigateToDetailScreen(song.id)
                    }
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
                            .padding(end = 20.dp)             // padding nejdřív
                            .size(80.dp)                      // čtvercová velikost
                            .clip(RoundedCornerShape(16.dp))  // zaoblení rohů
                    )
                }
                    ?: Icon(
                    imageVector = Icons.Filled.QuestionMark,
                    contentDescription = stringResource(R.string.album_cover_desc),
                    modifier = Modifier
                        .size(40.dp)

                )

                // Text pro název a umělce písně
                Text(
                    text = song.title + " - " + song.artist,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    modifier = Modifier
                        .align(Alignment.CenterVertically) // Vertikální zarovnání na střed
                        .weight(1f) // Zabere zbylý prostor
                        .padding(end = 8.dp)
                )

                // Ikona pro označení oblíbenosti
                Icon(
                    imageVector = if (song.isFavorite) Icons.Filled.Star else Icons.Filled.StarBorder,
                    contentDescription = if (song.isFavorite) stringResource(R.string.favorite_selected) else stringResource(R.string.favorite_unselected),
                    modifier = Modifier
                        .size(40.dp)
                        .clickable { viewModel.toggleFavorite(song) }.align(Alignment.CenterVertically)
                )
            }
        }
    }
    }}
}}
/*
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSongBottomSheet(
    onConfirm: (title: String, artist: String) -> Unit,
    onPickFile: () -> Unit,
    onDismiss: () -> Unit,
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
                text = stringResource(R.string.add_song_title),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text(stringResource(R.string.song_title_label)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = artist,
                onValueChange = { artist = it },
                label = { Text(stringResource(R.string.song_artist_label)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onPickFile,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.pick_file_button))
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (!title.isBlank() && !artist.isBlank()){
                    onConfirm(title, artist)}else{
                        //tady chici kod který změní v textfildu is erro na true, nebo tak něco
                    }
                    // showAnimation = true
                    //onDismiss()

                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.confirm_button))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSongBottomSheet(
    onConfirm: (title: String, artist: String) -> Unit,
    onPickFile: () -> Unit,
    onDismiss: () -> Unit,
) {
    var title by rememberSaveable { mutableStateOf("") }
    var artist by rememberSaveable { mutableStateOf("") }

    var isTitleError by remember { mutableStateOf(false) }
    var isArtistError by remember { mutableStateOf(false) }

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
                text = stringResource(R.string.add_song_title),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                    if (it.isNotBlank()) isTitleError = false
                },
                isError = isTitleError,
                label = { Text(stringResource(R.string.song_title_label)) },
                modifier = Modifier.fillMaxWidth()
            )
            if (isTitleError) {
                Text(
                    text = "Titul je povinný",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = artist,
                onValueChange = {
                    artist = it
                    if (it.isNotBlank()) isArtistError = false
                },
                isError = isArtistError,
                label = { Text(stringResource(R.string.song_artist_label)) },
                modifier = Modifier.fillMaxWidth()
            )
            if (isArtistError) {
                Text(
                    text = "Interpret je povinný",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onPickFile,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.pick_file_button))
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val titleBlank = title.isBlank()
                    val artistBlank = artist.isBlank()

                    isTitleError = titleBlank
                    isArtistError = artistBlank

                    if (!titleBlank && !artistBlank) {
                        onConfirm(title, artist)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.confirm_button))
            }
        }
    }
}
*/
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSongBottomSheet(
    onConfirm: (title: String, artist: String )-> Unit,
    onPickFile: () -> Unit,
    onDismiss: () -> Unit,
    selectedFileUri: Uri? // předáš z viewmodelu nebo screen jako stav
) {
    var title by rememberSaveable { mutableStateOf("") }
    var artist by rememberSaveable { mutableStateOf("") }

    var isTitleError by remember { mutableStateOf(false) }
    var isArtistError by remember { mutableStateOf(false) }
    var isUriError by remember { mutableStateOf(false) }
    LaunchedEffect(selectedFileUri) {
        if (selectedFileUri != null) {
            isUriError = false
        }
    }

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
                text = stringResource(R.string.add_song_title),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                    if (it.isNotBlank()) isTitleError = false
                },
                isError = isTitleError,
                label = { Text(stringResource(R.string.song_title_label)) },
                modifier = Modifier.fillMaxWidth()
            )
            if (isTitleError) {
                Text(
                    text = "Titul je povinný",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = artist,
                onValueChange = {
                    artist = it
                    if (it.isNotBlank()) isArtistError = false
                },
                isError = isArtistError,
                label = { Text(stringResource(R.string.song_artist_label)) },
                modifier = Modifier.fillMaxWidth()
            )
            if (isArtistError) {
                Text(
                    text = "Interpret je povinný",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    onPickFile()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isUriError) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = if (selectedFileUri != null) "Soubor vybrán" else stringResource(R.string.pick_file_button),
                    color = if (isUriError) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onPrimary
                )
            }
            if (isUriError) {
                Text(
                    text = "Soubor musí být vybrán",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val isTitleBlank = title.isBlank()
                    val isArtistBlank = artist.isBlank()
                    val isUriMissing = selectedFileUri == null

                    isTitleError = isTitleBlank
                    isArtistError = isArtistBlank
                    isUriError = isUriMissing

                    if (!isTitleBlank && !isArtistBlank && !isUriMissing) {
                        onConfirm(title,artist)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.confirm_button))
            }
        }
    }
}









@Composable
fun SongAddedAnimation(onAnimationFinished: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(2000) // animace trvá 2 sekundy
        onAnimationFinished()
    }
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.animation1746427934914))
    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = 1,
        speed = 1.0f,
        isPlaying = true,
        restartOnPlay = false,
        /*onFinished = {
            onAnimationFinished()
        }*/
    )

    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        LottieAnimation(
            composition = composition,
            progress = { progress },
            modifier = Modifier.size(200.dp)
        )
    }
}



