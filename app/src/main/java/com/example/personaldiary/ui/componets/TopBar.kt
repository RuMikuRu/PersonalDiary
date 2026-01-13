package com.example.personaldiary.ui.componets

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.personaldiary.R
import com.example.personaldiary.navigation.Navigation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarPrimary(title: String? = null, key: Navigation? = null) {
    TopAppBar(title = {
        Text(text = when (key) {
            is Navigation.CreateNote -> stringResource(R.string.create_note_screen_title)
            is Navigation.DetailNote -> ""
            is Navigation.Home -> stringResource(R.string.main_screen_title)
            null -> ""
        })
    })
}