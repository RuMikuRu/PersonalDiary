package com.example.personaldiary.ui.componets

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun TextFieldFullScreen(state: TextFieldState, modifier: Modifier = Modifier) {
    TextField(
        state = state,
        modifier = Modifier.fillMaxSize(),
    )
}

@Preview
@Composable
private fun TextFieldFullScreenPreview() {
    TextFieldFullScreen(state =  rememberTextFieldState(initialText = ""))
}

