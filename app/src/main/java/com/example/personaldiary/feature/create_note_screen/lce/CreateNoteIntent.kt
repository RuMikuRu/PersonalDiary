package com.example.personaldiary.feature.create_note_screen.lce

sealed class CreateNoteIntent {
    data class SaveNote(val title: String, val content: String) : CreateNoteIntent()
}