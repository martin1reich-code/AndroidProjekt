package com.example.project

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import cz.mendelu.pef.project.navigation.INavigationRouter
import cz.mendelu.pef.project.navigation.NavigationRouterImpl
import java.util.Locale
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SetingsScreen(navigation: INavigationRouter){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.nav_settings)) }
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
                    selected = false,
                    onClick = { navigation.navigateToFavoriteListScreen() },
                    icon = { Icon(Icons.Default.Star, contentDescription = stringResource(R.string.nav_favorites)) },
                    //label = { Text("Hledat") }
                )
                NavigationBarItem(
                    selected = true,
                    onClick = { /* navigation.navigateToSetingsScreen() */},
                    icon = { Icon(Icons.Default.Settings, contentDescription = stringResource(R.string.nav_settings)) },
                    //label = { Text("Profil") }
                )
            }
        }
    ) {
        SettingsContent(it)
    }
}

@Composable
fun SettingsContent(paddingValues: PaddingValues){
    LanguageSwitcher(paddingValues)



}
@Composable
fun LanguageSwitcher(paddingValues: PaddingValues) {
    val context = LocalContext.current
    val activity = context as? Activity

    // Načti uložený jazyk z prefs při prvním spuštění
    var currentLocale by remember {
        mutableStateOf(loadLocale(context))
    }

    fun changeLanguage(locale: Locale) {
        currentLocale = locale

        saveLocale(context, locale)

        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        context.resources.updateConfiguration(config, context.resources.displayMetrics)

        // Restart Activity, aby se jazyk projevil
        activity?.let {
            val intent = it.intent
            it.finish()
            it.startActivity(intent)
        }
    }

    Column(modifier = Modifier.padding(paddingValues)) {
        Button(onClick = { changeLanguage(Locale.ENGLISH) }) {
            Text("English")
        }
        Button(onClick = { changeLanguage(Locale("cs")) }) {
            Text("Čeština")
        }

        Text(text = context.getString(R.string.album_cover))
    }
}
fun saveLocale(context: Context, locale: Locale) {
    val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
    prefs.edit().putString("app_locale", locale.language).apply()
}
fun loadLocale(context: Context): Locale {
    val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
    val language = prefs.getString("app_locale", Locale.ENGLISH.language) ?: Locale.ENGLISH.language
    return Locale(language)
}



