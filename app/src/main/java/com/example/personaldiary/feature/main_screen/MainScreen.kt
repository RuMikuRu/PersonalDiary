package com.example.personaldiary.feature.main_screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

import com.example.personaldiary.navigation.Navigation
import com.example.personaldiary.ui.componets.CreateFloatingButton
import com.example.personaldiary.ui.componets.ExpandableFab
import com.example.personaldiary.ui.componets.TopBarPrimary

@Composable
fun MainScreen(
    viewModel: MainScreenViewModel = hiltViewModel(),
    backStack: SnapshotStateList<Navigation>
) {
    Scaffold(
        topBar = {
            TopBarPrimary(key = backStack.last())
        },
        floatingActionButton = {
            CreateFloatingButton {
                backStack.add(Navigation.CreateNote)
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Text(text = "Home")
        }
    }
}