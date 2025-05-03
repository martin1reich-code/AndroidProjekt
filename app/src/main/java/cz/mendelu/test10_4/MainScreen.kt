package cz.mendelu.test10_4

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cz.mendelu.pef.test10_4.navigation.Destination
import cz.mendelu.pef.test10_4.navigation.INavigationRouter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navigation: INavigationRouter) {

Scaffold(
topBar = {
    TopAppBar(title = {
        Text(text = "krevni tlak")
    })
},
floatingActionButton = {
    FloatingActionButton(onClick = {
        navigation.navigateToNewBloodeScreen()
    }) { }
}
) {
    MainScreenContet(paddingValues = it, navigation= navigation)
}
}
@Composable
fun MainScreenContet(paddingValues: PaddingValues, navigation: INavigationRouter){

    Box(modifier = Modifier.padding(paddingValues)) {
        Button(onClick = {
            navigation.navigateToListScreen()
        }, modifier = Modifier.fillMaxWidth()) {
            Text("zobraz sezanm")
        }
    }
}