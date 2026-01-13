package com.example.personaldiary.core.repositories.note_repository

import com.example.personaldiary.core.model.Note

interface NoteRepository {
    suspend fun saveNote(note: Note)
}