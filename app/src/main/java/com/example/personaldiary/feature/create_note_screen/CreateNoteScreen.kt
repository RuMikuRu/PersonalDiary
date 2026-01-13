package com.example.personaldiary.feature.create_note_screen

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.personaldiary.feature.create_note_screen.lce.CreateNoteIntent
import com.example.personaldiary.navigation.Navigation
import com.example.personaldiary.ui.componets.ExpandableFab
import com.example.personaldiary.ui.componets.TextFieldFullScreen
import com.example.personaldiary.ui.componets.TopBarPrimary
import com.example.personaldiary.ui.utility.FabState

@Composable
fun CreateNoteScreen(
    viewModel: CreateNoteViewModel = hiltViewModel(),
    backStack: SnapshotStateList<Navigation>
) {
    val textState = rememberTextFieldState(initialText = "")
    Scaffold(
        topBar = {
            TopBarPrimary(key = backStack.last())
        },
        floatingActionButton = {
            ExpandableFab(onSave = {
                viewModel.sendIntent(
                    CreateNoteIntent.SaveNote(
                        title = "Заметка",
                        content = textState.text.toString()
                    )
                )
                backStack.removeLastOrNull()
            })
        }
    ) { innerPadding ->
        Surface(modifier = Modifier.padding(innerPadding)) {
            TextFieldFullScreen(state = textState)
        }
    }
}