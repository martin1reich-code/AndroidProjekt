package com.example.project

import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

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
                    text = stringResource(R.string.mandatory),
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
                    text = stringResource(R.string.mandatory),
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
                    text = if (selectedFileUri != null) stringResource(R.string.favorite_selected) else stringResource(R.string.pick_file_button),
                    color = if (isUriError) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onPrimary
                )
            }
            if (isUriError) {
                Text(
                    text = stringResource(R.string.mandatory),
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