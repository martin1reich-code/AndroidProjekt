package pef.mendelu.exam_20250522.xreich

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.mendelu.pef.navigation.INavigationRouter


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTaskScreen(
    navigation: INavigationRouter,
){
    val viewModel = hiltViewModel<AddViewModel>()
    val state = viewModel.addUIState.collectAsStateWithLifecycle()
    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("add") },navigationIcon = {
                    IconButton(onClick = {
                        navigation.returnBack()
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                }

                )
        },

        ) {
        AddContent(it,actions = viewModel,state.value, navigation)
    }

}

@Composable
fun AddContent(
    paddingValues: PaddingValues,
    actions: AddViewModel,
    data: AddUIState,
    navigation: INavigationRouter,
){
    Column (modifier = Modifier.padding(paddingValues)){

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(text = "Otazka")
            },
            value = data.knowlege.question,
            onValueChange = {
                actions.onTextChanged(text = it, type = "question")
            },
            isError = data.taskTextError != null,
            supportingText = {
                if (data.taskTextError != null){
                    Text(text = stringResource(data.taskTextError!!))
                    //Text(text = context.getString(data.taskTextError!!))
                }
            }
        )
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(text = "Odpoved")
            },
            value = data.knowlege.answer,
            onValueChange = {
                actions.onTextChanged(text = it, type = "ansewer")
            },
            isError = data.taskTextError != null,
            supportingText = {
                if (data.taskTextError != null){
                    Text(text = stringResource(data.taskTextError!!))
                    //Text(text = context.getString(data.taskTextError!!))
                }
            }

        )
        val context = LocalContext.current
        Button(
            modifier = Modifier.fillMaxWidth()
            ,onClick = {
               if (actions.saveTask()) {
                navigation.returnBack()
               }else{

               }
            }) {
            Text("Ulozit")
        }

    }
}