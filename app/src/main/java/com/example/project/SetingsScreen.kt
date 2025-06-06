package com.example.project

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import cz.mendelu.pef.project.navigation.INavigationRouter
import cz.mendelu.pef.project.navigation.NavigationRouterImpl
import java.util.Locale
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.compose.material3.Typography
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

import androidx.datastore.preferences.preferencesDataStore


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SetingsScreen(navigation: INavigationRouter){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.nav_settings), modifier = Modifier.padding(horizontal = 16.dp)) }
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
fun SettingsContent(paddingValues: PaddingValues) {

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // Načti stav dark mode z DataStore (převod Flow na State)
    val darkModeEnabled by DarkModePreferences.getDarkMode(context).collectAsState(initial = false)

    Column(modifier = Modifier.padding(paddingValues).padding(horizontal = 32.dp, vertical = 8.dp)) {
        Text(stringResource(R.string.version) + "1.0.0")
        Spacer(modifier = Modifier.padding(8.dp))
        // Tady tvůj přepínač (Switch)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "Dark Mode")
            Spacer(modifier = Modifier.weight(1f))
            Switch(
                checked = darkModeEnabled,
                onCheckedChange = { enabled ->
                    scope.launch {
                        DarkModePreferences.saveDarkMode(context, enabled)
                    }
                }
            )
        }
        Spacer(modifier = Modifier.padding(8.dp))
        // Tady můžeš volat LanguageSwitcher, nebo další UI prvky
        LanguageSwitcher(paddingValues)
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageSwitcher(paddingValues: PaddingValues) {
    val context = LocalContext.current
    val activity = context as? Activity

    var currentLocale by remember { mutableStateOf(loadLocale(context)) }

    // Jazykové možnosti
    val languages = listOf(
        "English" to Locale.ENGLISH,
        "Čeština" to Locale("cs")
    )

    // Pro dropdown menu
    var expanded by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf(
        languages.firstOrNull { it.second.language == currentLocale.language }?.first ?: "Select language"
    ) }

    fun changeLanguage(locale: Locale) {
        currentLocale = locale
        selectedText = languages.firstOrNull { it.second == locale }?.first ?: locale.displayName

        saveLocale(context, locale)

        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        context.resources.updateConfiguration(config, context.resources.displayMetrics)

        activity?.let {
            val intent = it.intent
            it.finish()
            it.startActivity(intent)
        }
    }

    Column() {
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            TextField(
                readOnly = true,
                value = selectedText,
                onValueChange = {},
                label = { Text(stringResource(R.string.language)) },
                placeholder = { stringResource(R.string.language) },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
            ) {
                languages.forEach { (label, locale) ->
                    DropdownMenuItem(
                        text = { Text(label) },
                        onClick = {
                            expanded = false
                            changeLanguage(locale)
                        },modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))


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

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

object DarkModePreferences {
    private val DARK_MODE_KEY = booleanPreferencesKey("dark_mode_enabled")

    suspend fun saveDarkMode(context: Context, enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[DARK_MODE_KEY] = enabled
        }
    }

    fun getDarkMode(context: Context): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[DARK_MODE_KEY] ?: false
        }
    }
}

@Composable
fun DarkModeSwitcherWithDataStore(
    modifier: Modifier = Modifier,
    isDarkModeEnabled: Boolean,
    onDarkModeChanged: (Boolean) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Tmavý režim",
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = isDarkModeEnabled,
            onCheckedChange = { enabled ->
                scope.launch {
                    DarkModePreferences.saveDarkMode(context, enabled)
                }
                onDarkModeChanged(enabled)
            }
        )
    }
}
@Composable
fun ProjectTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) darkColorScheme() else lightColorScheme()

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}




