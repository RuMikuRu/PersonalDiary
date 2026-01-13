package com.example.personaldiary.feature.create_note_screen.lce

data class CreateNoteState(
    val title: String = "",
    val content: String = "",
    val tags: List<String> = emptyList(),
)
