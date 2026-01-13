package com.example.personaldiary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.personaldiary.feature.create_note_screen.CreateNoteScreen
import com.example.personaldiary.feature.main_screen.MainScreen
import com.example.personaldiary.navigation.Navigation
import com.example.personaldiary.ui.componets.CreateFloatingButton
import com.example.personaldiary.ui.componets.ExpandableFab
import com.example.personaldiary.ui.componets.TopBarPrimary
import com.example.personaldiary.ui.theme.PersonalDiaryTheme
import com.example.personaldiary.ui.utility.FabState
import com.example.personaldiary.ui.utility.FabType
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val backStack = remember { mutableStateListOf<Navigation>(Navigation.Home) }

            PersonalDiaryTheme {
                NavDisplay(
                    backStack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    entryProvider = { key ->
                        when (key) {
                            is Navigation.Home -> NavEntry(key) {
                                MainScreen(backStack = backStack)
                            }

                            is Navigation.CreateNote -> NavEntry(key) {
                                CreateNoteScreen(backStack = backStack)
                            }

                            is Navigation.DetailNote -> NavEntry(key) {
                            }
                        }
                    }
                )
            }
        }
    }
}