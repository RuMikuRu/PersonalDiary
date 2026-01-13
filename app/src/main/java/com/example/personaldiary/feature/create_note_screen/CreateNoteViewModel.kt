package com.example.personaldiary.feature.create_note_screen
import com.example.personaldiary.core.base.MVIViewModel
import com.example.personaldiary.core.model.Note
import com.example.personaldiary.core.repositories.note_repository.NoteRepository
import com.example.personaldiary.feature.create_note_screen.lce.CreateNoteIntent
import com.example.personaldiary.feature.create_note_screen.lce.CreateNoteState
import dagger.hilt.android.lifecycle.HiltViewModel
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class CreateNoteViewModel @Inject constructor(val noteRepository: NoteRepository) :
    MVIViewModel<CreateNoteState, CreateNoteIntent>(CreateNoteState()) {

    private suspend fun saveNote(note: Note) {
        noteRepository.saveNote(note)
    }

    override suspend fun handleIntent(intent: CreateNoteIntent) {
        when (intent) {
            is CreateNoteIntent.SaveNote -> {
                saveNote(
                    Note(
                        title = intent.title,
                        body = intent.content,
                        createdAt = Date.from(Date().toInstant()),
                        updateAt = Date.from(Date().toInstant())
                    )
                )
            }
        }
    }
}